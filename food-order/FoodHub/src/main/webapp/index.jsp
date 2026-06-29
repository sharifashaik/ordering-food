<%-- index.jsp - PREMIUM HOME PAGE --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="includes/header.jsp" %>
<%@ include file="includes/navbar.jsp" %>

<main>
    <!-- ═══════ HERO SECTION ═══════ -->
    <section class="hero-section">
        <div class="hero-bg">
            <div class="hero-overlay"></div>
        </div>
        <div class="container">
            <div class="row align-items-center min-vh-75">
                <div class="col-lg-6 hero-content">
                    <span class="hero-tagline">🍔 Fresh & Delicious</span>
                    <h1 class="hero-title">
                        Order Food<br>
                        <span class="highlight">Delivered Fresh</span>
                    </h1>
                    <p class="hero-text">
                        Discover the best restaurants in your city. 
                        Order your favorite meals online with just a few clicks.
                        From biryani to pizza, we've got you covered.
                    </p>
                    <div class="hero-buttons">
                        <a href="Restaurants" class="btn-hero-primary">
                            <i class="fas fa-utensils me-2"></i> Browse Restaurants
                        </a>
                        <a href="#cuisines" class="btn-hero-outline">
                            <i class="fas fa-search me-2"></i> Explore Cuisines
                        </a>
                    </div>
                    
                    <div class="hero-stats">
                        <div class="hero-stat">
                            <div class="hero-stat-number">500+</div>
                            <div class="hero-stat-label">Restaurants</div>
                        </div>
                        <div class="hero-stat">
                            <div class="hero-stat-number">10K+</div>
                            <div class="hero-stat-label">Happy Customers</div>
                        </div>
                        <div class="hero-stat">
                            <div class="hero-stat-number">30 min</div>
                            <div class="hero-stat-label">Avg Delivery</div>
                        </div>
                    </div>
                </div>
                <div class="col-lg-6 d-none d-lg-block">
                    <div class="hero-image-wrapper">
                        <img src="https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=800&q=80" 
                             alt="Delicious Food" class="hero-image">
                        <div class="floating-card food-card-1">
                            <i class="fas fa-pizza-slice"></i> Pizza
                        </div>
                        <div class="floating-card food-card-2">
                            <i class="fas fa-hamburger"></i> Burger
                        </div>
                        <div class="floating-card food-card-3">
                            <i class="fas fa-bowl-food"></i> Biryani
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- ═══════ CUISINE CATEGORIES ═══════ -->
    <section id="cuisines" class="section-premium section-cream">
        <div class="container">
            <div class="section-header">
                <span class="section-label">Explore</span>
                <h2 class="section-title">Popular Cuisines</h2>
                <p class="section-subtitle">
                    Discover amazing food from the best restaurants in your city
                </p>
                <div class="section-divider"></div>
            </div>
            
            <div class="row g-4">
                <div class="col-lg-3 col-md-6">
                    <a href="Restaurants?cuisine=Indian" class="cuisine-card">
                        <div class="cuisine-icon">
                            <i class="fas fa-utensils"></i>
                        </div>
                        <h5>Indian</h5>
                        <p>Biryani, Curry, Tandoor</p>
                    </a>
                </div>
                <div class="col-lg-3 col-md-6">
                    <a href="Restaurants?cuisine=Italian" class="cuisine-card">
                        <div class="cuisine-icon">
                            <i class="fas fa-pizza-slice"></i>
                        </div>
                        <h5>Italian</h5>
                        <p>Pizza, Pasta, Risotto</p>
                    </a>
                </div>
                <div class="col-lg-3 col-md-6">
                    <a href="Restaurants?cuisine=Chinese" class="cuisine-card">
                        <div class="cuisine-icon">
                            <i class="fas fa-bowl-food"></i>
                        </div>
                        <h5>Chinese</h5>
                        <p>Noodles, Dimsum, Fried Rice</p>
                    </a>
                </div>
                <div class="col-lg-3 col-md-6">
                    <a href="Restaurants?cuisine=American" class="cuisine-card">
                        <div class="cuisine-icon">
                            <i class="fas fa-hamburger"></i>
                        </div>
                        <h5>American</h5>
                        <p>Burgers, Fries, Steak</p>
                    </a>
                </div>
            </div>
        </div>
    </section>

    <!-- ═══════ FEATURES ═══════ -->
    <section class="section-premium section-white">
        <div class="container">
            <div class="section-header">
                <span class="section-label">Why FoodHub</span>
                <h2 class="section-title">Why Choose Us</h2>
                <p class="section-subtitle">
                    We make ordering food simple, fast, and delicious
                </p>
                <div class="section-divider"></div>
            </div>
            
            <div class="row g-4">
                <div class="col-lg-4 col-md-6">
                    <div class="feature-card">
                        <div class="feature-icon-wrapper">
                            <i class="fas fa-truck-fast"></i>
                        </div>
                        <h5 class="feature-title">Fast Delivery</h5>
                        <p class="feature-text">
                            Get your food delivered hot and fresh within 30 minutes
                        </p>
                    </div>
                </div>
                <div class="col-lg-4 col-md-6">
                    <div class="feature-card">
                        <div class="feature-icon-wrapper">
                            <i class="fas fa-shield-alt"></i>
                        </div>
                        <h5 class="feature-title">Secure Payments</h5>
                        <p class="feature-text">
                            Safe and secure payment options with multiple methods
                        </p>
                    </div>
                </div>
                <div class="col-lg-4 col-md-6">
                    <div class="feature-card">
                        <div class="feature-icon-wrapper">
                            <i class="fas fa-star"></i>
                        </div>
                        <h5 class="feature-title">Best Quality</h5>
                        <p class="feature-text">
                            Only the best restaurants with verified quality standards
                        </p>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- ═══════ CTA SECTION ═══════ -->
    <section class="cta-premium">
        <div class="cta-bg"></div>
        <div class="cta-overlay"></div>
        <div class="container">
            <div class="cta-content">
                <span class="hero-tagline">Hungry?</span>
                <h2 class="cta-title">Order Now & Get <span class="highlight">20% Off</span></h2>
                <p class="cta-text">
                    First order? Use code <strong>FOODHUB20</strong> at checkout
                </p>
                <div class="d-flex gap-3 justify-content-center flex-wrap">
                    <a href="Restaurants" class="btn-hero-primary">
                        <i class="fas fa-utensils"></i> Browse Restaurants
                    </a>
                    <a href="register.jsp" class="btn-hero-outline">
                        <i class="fas fa-user-plus"></i> Sign Up
                    </a>
                </div>
            </div>
        </div>
    </section>
</main>

<%@ include file="includes/footer.jsp" %>