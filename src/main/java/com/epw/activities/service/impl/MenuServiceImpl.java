package com.epw.activities.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.epw.activities.dto.MenuOptionResponse;
import com.epw.activities.entity.Role;
import com.epw.activities.service.MenuService;

@Service
public class MenuServiceImpl implements MenuService {

    @Override
    public List<MenuOptionResponse> getMenuByRole(String role) {
        Role userRole;
        try {
            userRole = Role.valueOf(role.toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid role: " + role);
        }

        return switch (userRole) {
            case ADMIN -> adminMenu();
            default -> userMenu();
        };
    }

    private List<MenuOptionResponse> userMenu() {
        return List.of(
                new MenuOptionResponse("departments", "Departments"),
                new MenuOptionResponse("tmo", "TMO"),
                new MenuOptionResponse("aboutUs", "About Us")
        );
    }

    private List<MenuOptionResponse> adminMenu() {
        List<MenuOptionResponse> menu = new ArrayList<>(userMenu());
        menu.add(new MenuOptionResponse("customers", "Customers"));
        return menu;
    }
}
