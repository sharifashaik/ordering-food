<%-- includes/footer.jsp - PREMIUM FOOTER --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<footer class="footer-premium">
    <div class="container">
        <div class="row g-4">
            <!-- Brand -->
            <div class="col-lg-4 col-md-6">
                <div class="footer-brand">
                    <i class="fas fa-utensils" style="color: var(--primary-light);"></i>
                    FoodHub
                    <span class="brand-dot"></span>
                </div>
                <p class="footer-desc">
                    Order your favorite meals from the best restaurants in your city.
                    Fresh, delicious, and delivered hot to your doorstep.
                </p>
                <div class="footer-social">
                    <!-- Instagram -->
                    <a href="https://www.instagram.com/foodhub_official" target="_blank" aria-label="Instagram">
                        <i class="fab fa-instagram"></i>
                    </a>
                    
                    <!-- Facebook -->
                    <a href="https://www.facebook.com/foodhub" target="_blank" aria-label="Facebook">
                        <i class="fab fa-facebook-f"></i>
                    </a>
                    
                    <!-- Twitter -->
                    <a href="https://twitter.com/foodhub" target="_blank" aria-label="Twitter">
                        <i class="fab fa-twitter"></i>
                    </a>
                    
                    <!-- YouTube -->
                    <a href="https://www.youtube.com/c/foodhub" target="_blank" aria-label="YouTube">
                        <i class="fab fa-youtube"></i>
                    </a>
                </div>
            </div>
            
            <!-- Quick Links -->
            <div class="col-lg-2 col-md-6">
                <h5>Quick Links</h5>
                <ul class="footer-links">
                    <li><a href="Restaurants"><i class="fas fa-utensils me-2"></i>Browse Restaurants</a></li>
                    <li><a href="MyOrders"><i class="fas fa-shopping-bag me-2"></i>My Orders</a></li>
                    <li><a href="Cart"><i class="fas fa-shopping-cart me-2"></i>Cart</a></li>
                </ul>
            </div>
            
            <!-- Company -->
            <div class="col-lg-2 col-md-6">
                <h5>Company</h5>
                <ul class="footer-links">
                    <li><a href="#"><i class="fas fa-info-circle me-2"></i>About Us</a></li>
                    <li><a href="#"><i class="fas fa-briefcase me-2"></i>Careers</a></li>
                    <li><a href="#"><i class="fas fa-envelope me-2"></i>Contact</a></li>
                </ul>
            </div>
            
            <!-- Contact -->
            <div class="col-lg-4 col-md-6">
                <h5>Get in Touch</h5>
                <ul class="footer-links">
                    <li>
                        <a href="mailto:hello@foodhub.com">
                            <i class="fas fa-envelope me-2" style="color: var(--primary-light);"></i>
                            hello@foodhub.com
                        </a>
                    </li>
                    <li>
                        <a href="tel:+9019314638">
                            <i class="fas fa-phone me-2" style="color: var(--primary-light);"></i>
                            +91 9019314638
                        </a>
                    </li>
                    <li>
                        <a href="#">
                            <i class="fas fa-map-marker-alt me-2" style="color: var(--primary-light);"></i>
                            Bidar, Karnataka - 585328
                        </a>
                    </li>
                    <li>
                        <a href="#">
                            <i class="fas fa-clock me-2" style="color: var(--primary-light);"></i>
                            Mon-Sat: 9AM - 11PM
                        </a>
                    </li>
                </ul>
            </div>
        </div>
        
        <!-- Bottom Bar -->
        <div class="footer-bottom">
            <div class="row align-items-center">
                <div class="col-md-6">
                    <p>
                        &copy; 2026 <strong>FoodHub</strong>. All rights reserved.
                        <span style="opacity: 0.4; margin-left: 10px;">
                            <i class="fas fa-heart" style="color: var(--primary-light);"></i>
                            Made with love
                        </span>
                    </p>
                </div>
                <div class="col-md-6 text-md-end">
                    <p>
                        <a href="#" class="me-3" style="color: rgba(255,255,255,0.5); text-decoration: none; font-size: 0.85rem;">Privacy Policy</a>
                        <a href="#" class="me-3" style="color: rgba(255,255,255,0.5); text-decoration: none; font-size: 0.85rem;">Terms of Service</a>
                        <a href="#" style="color: rgba(255,255,255,0.5); text-decoration: none; font-size: 0.85rem;">Sitemap</a>
                    </p>
                </div>
            </div>
        </div>
    </div>
</footer>

<!-- Bootstrap JS Bundle -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

<!-- Custom JavaScript -->
<script src="js/script.js"></script>

<!-- Navbar scroll effect -->
<script>
    (function() {
        // Navbar scroll effect
        var navbar = document.querySelector('.navbar-premium');
        if (navbar) {
            window.addEventListener('scroll', function() {
                if (window.scrollY > 50) {
                    navbar.classList.add('scrolled');
                } else {
                    navbar.classList.remove('scrolled');
                }
            });
        }
        
        // Animate on scroll
        var observer = new IntersectionObserver(function(entries) {
            entries.forEach(function(entry) {
                if (entry.isIntersecting) {
                    entry.target.classList.add('visible');
                }
            });
        }, { threshold: 0.1 });
        
        document.querySelectorAll('.animate-on-scroll, .feature-card, .restaurant-card, .stat-card-premium, .cuisine-card').forEach(function(el) {
            if (!el.classList.contains('visible')) {
                observer.observe(el);
            }
        });
    })();
</script>

<!-- Optional: Social Media Hover Effects -->
<style>
    /* Social Media Brand Colors on Hover - Optional */
    .footer-social a:hover .fa-facebook-f {
        color: #1877F2;
    }
    
    .footer-social a:hover .fa-youtube {
        color: #FF0000;
    }
    
    .footer-social a:hover .fa-instagram {
        color: #E4405F;
    }
    
    .footer-social a:hover .fa-twitter {
        color: #1DA1F2;
    }
</style>

</body>
</html>