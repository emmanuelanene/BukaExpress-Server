package com.emmanuelanene.BukaExpress.menu.services;

import com.emmanuelanene.BukaExpress.menu.dtos.MenuDTO;
import com.emmanuelanene.BukaExpress.response.Response;

import java.util.List;

public interface MenuService {

    Response<MenuDTO> createMenu(MenuDTO menuDTO);
    Response<MenuDTO> updateMenu(MenuDTO menuDTO);
    Response<MenuDTO> getMenuById(Long id);
    Response<?> deleteMenu(Long id);
    Response<List<MenuDTO>> getMenus(Long categoryId, String search);

}
