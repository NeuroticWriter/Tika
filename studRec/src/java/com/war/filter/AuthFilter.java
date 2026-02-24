//package com.war.filter;
//
//import java.io.IOException;
//import javax.servlet.*;
//import javax.servlet.annotation.WebFilter;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
//@WebFilter("*.xhtml")
//public class AuthFilter implements Filter {
//
//    private static final String TAG = "[AuthFilter] ";
//
//    @Override
//    public void init(FilterConfig filterConfig) {
//        System.out.println(TAG + "AuthFilter initialized.");
//    }
//
//    @Override
//    public void destroy() {
//        System.out.println(TAG + "AuthFilter destroyed.");
//    }
//
//    @Override
//    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
//            throws IOException, ServletException {
//
//        HttpServletRequest req = (HttpServletRequest) request;
//        HttpServletResponse res = (HttpServletResponse) response;
//
//        String reqURI = req.getRequestURI();
//        String contextPath = req.getContextPath();
//        String fullURL = req.getRequestURL().toString();
//
//        System.out.println(TAG + "Intercepting request: " + reqURI);
//        System.out.println(TAG + "Full URL: " + fullURL);
//
//        HttpSession session = req.getSession(false);
//
//        boolean isLoggedIn = false;
//        Integer loggedInUserId = null;
//        if (session != null) {
//            loggedInUserId = (Integer) session.getAttribute("loggedInUserId");
//            isLoggedIn = (loggedInUserId != null);
//            System.out.println(TAG + "Session ID: " + session.getId());
//            System.out.println(TAG + "Session Exists: true");
//            System.out.println(TAG + "loggedInUserId from session: " + loggedInUserId);
//        } else {
//            System.out.println(TAG + "Session does not exist or is new.");
//        }
//
//        boolean isLoginPage = reqURI.contains("login.xhtml");
//        boolean isResource = reqURI.contains("javax.faces.resource"); // For JSF resources (CSS, JS, images)
//        boolean isRootPath = "/".equals(reqURI) || (contextPath + "/").equals(reqURI); // Handle root path if it maps to login
//
//        System.out.println(TAG + "isLoggedIn: " + isLoggedIn);
//        System.out.println(TAG + "isLoginPage: " + isLoginPage);
//        System.out.println(TAG + "isResource: " + isResource);
//        System.out.println(TAG + "isRootPath: " + isRootPath);
//
//        if (isLoggedIn || isLoginPage || isResource || isRootPath) {
//            System.out.println(TAG + "Access GRANTED for URI: " + reqURI);
//            chain.doFilter(request, response);
//        } else {
//            System.out.println(TAG + "Access DENIED for URI: " + reqURI + ". Redirecting to " + contextPath + "/login.xhtml");
//            res.sendRedirect(contextPath + "/login.xhtml");
//        }
//    }
//}
