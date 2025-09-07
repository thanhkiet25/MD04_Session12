package com.ra.controller;

import com.ra.dto.CustomerDtoLogin;
import com.ra.dto.CustomerDtoRegister;
import com.ra.model.Customer;
import com.ra.model.CustomerLogin;
import com.ra.model.Role;
import com.ra.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;
    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("customerRegister", new CustomerDtoRegister());
        return "/customers/register";
    }

    @PostMapping("/register")
    public String handleRegister(@Valid  @ModelAttribute ("customer") CustomerDtoRegister customerDtoRegister, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("customerRegister", customerDtoRegister);
            return "/customers/register";
        }
        Customer customer = customerService.register(customerDtoRegister);
        if (customer == null) {
            redirectAttributes.addFlashAttribute("message", "Đăng ký thất bại");
            model.addAttribute("customerRegister", customerDtoRegister);
            return "/customers/register";
        }else{
            redirectAttributes.addFlashAttribute("message","Đăng ký thành công");
            return "redirect:/login";
        }
    }

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("customerLogin", new CustomerDtoLogin());
        return "/customers/login";
    }

    @PostMapping("/login")
    public String handleLogin(@Valid @ModelAttribute("customer") CustomerDtoLogin customerDtoLogin, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("customerLogin",customerDtoLogin);
            return "/customers/login";
        }
        Customer customer = customerService.login(customerDtoLogin);
        if (customer == null) {
            model.addAttribute("message", "Đăng nhập thất bại");
            model.addAttribute("customerLogin",customerDtoLogin);
            return "/customers/login";
        }else {
            CustomerLogin.customer = customer;
            if(customer.getRole().equals(Role.ADMIN)){
                redirectAttributes.addFlashAttribute("message","Đăng nhập thành công");
                return "redirect:/books";
            }else{
                redirectAttributes.addFlashAttribute("message","Đăng nhập thành công");
                return "redirect:/home";
            }

        }
    }
}
