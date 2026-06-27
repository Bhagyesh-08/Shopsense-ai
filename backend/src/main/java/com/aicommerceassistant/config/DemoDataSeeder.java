package com.aicommerceassistant.config;

import com.aicommerceassistant.dto.activity.SearchHistoryRecordRequest;
import com.aicommerceassistant.dto.activity.WishlistSaveRequest;
import com.aicommerceassistant.dto.price.PriceRecordRequest;
import com.aicommerceassistant.entity.UserAccount;
import com.aicommerceassistant.entity.UserRole;
import com.aicommerceassistant.repository.PriceHistoryRepository;
import com.aicommerceassistant.repository.SearchHistoryRepository;
import com.aicommerceassistant.repository.UserRepository;
import com.aicommerceassistant.repository.WishlistRepository;
import com.aicommerceassistant.service.activity.SearchHistoryService;
import com.aicommerceassistant.service.activity.WishlistService;
import com.aicommerceassistant.service.price.PriceTrackingService;
import com.aicommerceassistant.security.UserPrincipal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component
@Profile({"default", "dev", "docker"})
public class DemoDataSeeder implements CommandLineRunner {

    private static final String DEMO_EMAIL = "demo@aicommerce.ai";
    private static final String DEMO_PASSWORD = "DemoPass123!";

    private final UserRepository userRepository;
    private final SearchHistoryRepository searchHistoryRepository;
    private final WishlistRepository wishlistRepository;
    private final PriceHistoryRepository priceHistoryRepository;
    private final PasswordEncoder passwordEncoder;
    private final SearchHistoryService searchHistoryService;
    private final WishlistService wishlistService;
    private final PriceTrackingService priceTrackingService;

    public DemoDataSeeder(UserRepository userRepository,
                          SearchHistoryRepository searchHistoryRepository,
                          WishlistRepository wishlistRepository,
                          PriceHistoryRepository priceHistoryRepository,
                          PasswordEncoder passwordEncoder,
                          SearchHistoryService searchHistoryService,
                          WishlistService wishlistService,
                          PriceTrackingService priceTrackingService) {
        this.userRepository = userRepository;
        this.searchHistoryRepository = searchHistoryRepository;
        this.wishlistRepository = wishlistRepository;
        this.priceHistoryRepository = priceHistoryRepository;
        this.passwordEncoder = passwordEncoder;
        this.searchHistoryService = searchHistoryService;
        this.wishlistService = wishlistService;
        this.priceTrackingService = priceTrackingService;
    }

    @Override
    public void run(String... args) {
        UserAccount demoUser = userRepository.findByEmailIgnoreCase(DEMO_EMAIL)
                .orElseGet(this::createDemoUser);
        UserPrincipal principal = UserPrincipal.from(demoUser);

        if (searchHistoryRepository.countByUserId(demoUser.getId()) == 0) {
            seedSearchHistory(principal);
        }

        if (wishlistRepository.countByUserId(demoUser.getId()) == 0) {
            seedWishlist(principal);
        }

        if (priceHistoryRepository.findByProductIdOrderByRecordedAtAsc("demo-backpack-001").isEmpty()) {
            seedPriceHistory();
        }
    }

    private UserAccount createDemoUser() {
        UserAccount user = new UserAccount();
        user.setFullName("Demo Shopper");
        user.setEmail(DEMO_EMAIL);
        user.setPasswordHash(passwordEncoder.encode(DEMO_PASSWORD));
        user.setRole(UserRole.USER);
        user.setEnabled(true);
        return userRepository.save(user);
    }

    private void seedSearchHistory(UserPrincipal principal) {
        searchHistoryService.recordSearch(principal, new SearchHistoryRecordRequest(
                "I need a black laptop bag under ₹3000 for college",
                "backpack",
                3000.0,
                4));
        searchHistoryService.recordSearch(principal, new SearchHistoryRecordRequest(
                "Suggest gaming headphones below ₹5000",
                "headphones",
                5000.0,
                6));
    }

    private void seedWishlist(UserPrincipal principal) {
        wishlistService.addItem(principal, new WishlistSaveRequest(
                "demo-backpack-001",
                "Black Laptop Backpack",
                "Myntra"));
        wishlistService.addItem(principal, new WishlistSaveRequest(
                "demo-shoes-002",
                "Running Shoes for Daily Jogging",
                "Ajio"));
    }

    private void seedPriceHistory() {
        priceTrackingService.recordPrice(new PriceRecordRequest(
                "demo-backpack-001",
                "Black Laptop Backpack",
                "Myntra",
                BigDecimal.valueOf(2299)));
        priceTrackingService.recordPrice(new PriceRecordRequest(
                "demo-backpack-001",
                "Black Laptop Backpack",
                "Myntra",
                BigDecimal.valueOf(1899)));
        priceTrackingService.recordPrice(new PriceRecordRequest(
                "demo-backpack-001",
                "Black Laptop Backpack",
                "Myntra",
                BigDecimal.valueOf(1799)));
        priceTrackingService.recordPrice(new PriceRecordRequest(
                "demo-shoes-002",
                "Running Shoes for Daily Jogging",
                "Ajio",
                BigDecimal.valueOf(3299)));
        priceTrackingService.recordPrice(new PriceRecordRequest(
                "demo-shoes-002",
                "Running Shoes for Daily Jogging",
                "Ajio",
                BigDecimal.valueOf(2999)));
    }
}
