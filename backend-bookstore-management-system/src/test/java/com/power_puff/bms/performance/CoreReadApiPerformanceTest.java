package com.power_puff.bms.performance;

import com.power_puff.bms.product.entity.Product;
import com.power_puff.bms.product.repository.ProductRepository;
import com.power_puff.bms.purchase.entity.PurchaseOrder;
import com.power_puff.bms.purchase.entity.PurchaseOrderStatus;
import com.power_puff.bms.purchase.repository.PurchaseOrderRepository;
import com.power_puff.bms.sale.entity.Sale;
import com.power_puff.bms.sale.repository.SaleRepository;
import com.power_puff.bms.school.entity.School;
import com.power_puff.bms.school.repository.SchoolRepository;
import com.power_puff.bms.supplier.entity.Supplier;
import com.power_puff.bms.supplier.repository.SupplierRepository;
import com.power_puff.bms.user.entity.User;
import com.power_puff.bms.user.entity.UserRole;
import com.power_puff.bms.user.repository.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Repeatable CI-side API latency sampling for the read paths named in issue #296.
 *
 * The test asserts successful responses and emits p50/p95 measurements. It deliberately
 * does not enforce the three-second NFR on shared GitHub runners; that threshold is
 * accepted only on the documented low-spec Windows target machine.
 */
@SpringBootTest
@ActiveProfiles("test")
class CoreReadApiPerformanceTest {

    private static final int FIXTURE_SIZE = 200;
    private static final int SAMPLE_COUNT = 20;
    private static final ZoneId SHOP_ZONE = ZoneId.of("Asia/Karachi");

    @Autowired
    private WebApplicationContext applicationContext;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private SchoolRepository schoolRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;

    @Autowired
    private UserRepository userRepository;

    private MockMvc mockMvc;
    private Long userId;
    private String suffix;
    private LocalDate reportDate;
    private final List<Integer> productIds = new ArrayList<>();
    private final List<Integer> saleIds = new ArrayList<>();
    private final List<Integer> schoolIds = new ArrayList<>();
    private final List<Integer> supplierIds = new ArrayList<>();
    private final List<Integer> purchaseOrderIds = new ArrayList<>();

    @BeforeEach
    void createDeterministicReadDataset() {
        mockMvc = MockMvcBuilders.webAppContextSetup(applicationContext)
                .apply(springSecurity())
                .build();

        suffix = UUID.randomUUID().toString().replace("-", "");
        reportDate = LocalDate.now(SHOP_ZONE);

        User admin = userRepository.saveAndFlush(new User(
                "core-read-performance-" + suffix,
                "already-encoded-test-hash",
                "Core Read Performance Admin",
                UserRole.ADMIN));
        userId = admin.getId();

        List<Product> products = new ArrayList<>();
        for (int index = 0; index < FIXTURE_SIZE; index++) {
            products.add(new Product(
                    "PERF-" + suffix + "-" + index,
                    "Performance Product " + index,
                    "Performance Author",
                    new BigDecimal("125.50"),
                    index % 2 == 0 ? 3 : 20,
                    5));
        }
        List<Product> savedProducts = productRepository.saveAll(products);
        productRepository.flush();
        savedProducts.forEach(product -> productIds.add(product.getId()));

        List<School> schools = new ArrayList<>();
        List<Supplier> suppliers = new ArrayList<>();
        for (int index = 0; index < FIXTURE_SIZE; index++) {
            schools.add(new School("Performance School " + suffix + " " + index,
                    "Contact " + index, null, null));
            suppliers.add(new Supplier("Performance Supplier " + suffix + " " + index,
                    null, null));
        }
        List<School> savedSchools = schoolRepository.saveAll(schools);
        schoolRepository.flush();
        savedSchools.forEach(school -> schoolIds.add(school.getId()));

        List<Supplier> savedSuppliers = supplierRepository.saveAll(suppliers);
        supplierRepository.flush();
        savedSuppliers.forEach(supplier -> supplierIds.add(supplier.getId()));

        List<PurchaseOrder> purchaseOrders = new ArrayList<>();
        for (int index = 0; index < FIXTURE_SIZE; index++) {
            purchaseOrders.add(new PurchaseOrder(
                    savedSuppliers.get(index),
                    reportDate.minusDays(index % 30),
                    PurchaseOrderStatus.ORDERED,
                    null,
                    admin));
        }
        List<PurchaseOrder> savedPurchaseOrders = purchaseOrderRepository.saveAll(purchaseOrders);
        purchaseOrderRepository.flush();
        savedPurchaseOrders.forEach(order -> purchaseOrderIds.add(order.getId()));

        Instant startOfDay = reportDate.atStartOfDay(SHOP_ZONE).toInstant();
        List<Sale> sales = new ArrayList<>();
        for (int index = 0; index < FIXTURE_SIZE; index++) {
            sales.add(new Sale(
                    startOfDay.plusSeconds(index * 60L),
                    "Performance Customer " + index,
                    new BigDecimal("251.00"),
                    admin));
        }
        List<Sale> savedSales = saleRepository.saveAll(sales);
        saleRepository.flush();
        savedSales.forEach(sale -> saleIds.add(sale.getId()));
    }

    @AfterEach
    void removePerformanceDataset() {
        if (!purchaseOrderIds.isEmpty()) {
            purchaseOrderRepository.deleteAllById(purchaseOrderIds);
        }
        if (!saleIds.isEmpty()) {
            saleRepository.deleteAllById(saleIds);
        }
        if (!schoolIds.isEmpty()) {
            schoolRepository.deleteAllById(schoolIds);
        }
        if (!supplierIds.isEmpty()) {
            supplierRepository.deleteAllById(supplierIds);
        }
        if (!productIds.isEmpty()) {
            productRepository.deleteAllById(productIds);
        }
        if (userId != null) {
            userRepository.deleteById(userId);
        }
    }

    @Test
    void samplesAllCoreReadEndpointsAgainstTwoHundredLocalRecords() throws Exception {
        measure("products.list", ignored -> adminRequest(get("/api/products")));
        measure("products.search", ignored -> adminRequest(
                get("/api/products").param("search", "PERF-" + suffix)));
        measure("products.low-stock", ignored -> adminRequest(get("/api/products/low-stock")));
        measure("dashboard.summary", ignored -> adminRequest(get("/api/dashboard")));
        measure("schools.list", ignored -> adminRequest(get("/api/schools")));
        measure("suppliers.list", ignored -> adminRequest(get("/api/suppliers")));
        measure("purchase-orders.list", ignored -> adminRequest(get("/api/purchase-orders")));
        measure("reports.sales", ignored -> adminRequest(
                get("/api/reports/sales")
                        .param("startDate", reportDate.toString())
                        .param("endDate", reportDate.toString())));
        measure("reports.inventory", ignored -> adminRequest(get("/api/reports/inventory")));
    }

    private MockHttpServletRequestBuilder adminRequest(MockHttpServletRequestBuilder request) {
        return request
                .with(SecurityMockMvcRequestPostProcessors.user("core-performance-admin")
                        .roles("ADMIN"))
                .accept(MediaType.APPLICATION_JSON);
    }

    private void measure(
            String endpoint,
            Function<Integer, MockHttpServletRequestBuilder> requestFactory) throws Exception {
        List<Long> samplesMillis = new ArrayList<>(SAMPLE_COUNT);

        for (int sample = 0; sample < SAMPLE_COUNT; sample++) {
            long startedAt = System.nanoTime();
            MvcResult result = mockMvc.perform(requestFactory.apply(sample))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andReturn();
            long elapsedMillis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startedAt);

            assertTrue(result.getResponse().getContentAsString().length() > 0,
                    endpoint + " returned an empty response.");
            samplesMillis.add(elapsedMillis);
        }

        Collections.sort(samplesMillis);
        long p50 = samplesMillis.get((int) Math.floor((SAMPLE_COUNT - 1) * 0.50));
        long p95 = samplesMillis.get((int) Math.ceil(SAMPLE_COUNT * 0.95) - 1);
        long min = samplesMillis.getFirst();
        long max = samplesMillis.getLast();

        System.out.printf(
                "CORE_READ_PERF endpoint=%s dataset=200 samples=%d p50_ms=%d p95_ms=%d min_ms=%d max_ms=%d%n",
                endpoint, SAMPLE_COUNT, p50, p95, min, max);
    }
}
