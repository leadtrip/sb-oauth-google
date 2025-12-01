package wood.mike.sboauthgoogle.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @GetMapping("/profile")
    public String profile(Model model, @AuthenticationPrincipal OAuth2User oauthUser) {

        model.addAttribute("name", oauthUser.getAttribute("name"));
        model.addAttribute("email", oauthUser.getAttribute("email"));
        model.addAttribute("photo", oauthUser.getAttribute("picture"));

        return "profile";
    }
}
