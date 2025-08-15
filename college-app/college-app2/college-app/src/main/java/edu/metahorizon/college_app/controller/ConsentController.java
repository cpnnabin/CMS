package edu.metahorizon.college_app.controller;

import org.springframework.security.oauth2.core.endpoint.OAuth2AuthorizationRequest;
import org.springframework.security.oauth2.core.endpoint.OAuth2ParameterNames;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@Controller
public class ConsentController {

    @GetMapping("/oauth2/consent")
    public String consentPage(HttpServletRequest request, Model model) {
        OAuth2AuthorizationRequest authorizationRequest = (OAuth2AuthorizationRequest)
                request.getSession().getAttribute("authorization_request");
        if (authorizationRequest == null) {
            return "redirect:/error";
        }

        model.addAttribute("clientId", authorizationRequest.getClientId());
        model.addAttribute("scopes", authorizationRequest.getScopes());
        model.addAttribute("state", authorizationRequest.getState());
        model.addAttribute("redirectUri", authorizationRequest.getRedirectUri());
        return "oauth2-consent";
    }

    @PostMapping("/oauth2/consent")
    public String processConsent(@RequestParam Map<String, String> parameters, HttpServletRequest request) {
        OAuth2AuthorizationRequest authorizationRequest = (OAuth2AuthorizationRequest)
                request.getSession().getAttribute("authorization_request");
        if (authorizationRequest == null) {
            return "redirect:/error";
        }

        boolean approval = "true".equals(parameters.get("approve"));
        Map<String, Object> consentParameters = new HashMap<>();
        consentParameters.put(OAuth2ParameterNames.STATE, authorizationRequest.getState());
        consentParameters.put("user_oauth_approval", approval);
        if (approval) {
            consentParameters.put("scope", parameters.get("scope"));
        }

        String redirectUri = authorizationRequest.getRedirectUri();
        StringBuilder redirectUrl = new StringBuilder(redirectUri);
        if (redirectUri.contains("?")) {
            redirectUrl.append("&");
        } else {
            redirectUrl.append("?");
        }
        redirectUrl.append("consent=" + (approval ? "approved" : "denied"));

        return "redirect:" + redirectUrl.toString();
    }
}