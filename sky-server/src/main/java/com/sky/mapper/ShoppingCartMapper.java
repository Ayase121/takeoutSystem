package com.sky.mapper;

import com.sky.entity.ShoppingCart;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ShoppingCartMapper {

    /**
     * 添加购物车数据
     * @param shoppingCart
     */
    void add(ShoppingCart shoppingCart);

    /**
     * 查看购物车
     * @return
     */
    List<ShoppingCart> list(ShoppingCart shoppingCart);

    /**
     * 修改购物车数据
     * @param shoppingCart
     */
    @Update("update shopping_cart set number = #{number} where id=#{id} ")
    void updateNumber(ShoppingCart shoppingCart);

    /**
     * 清空购物车
     * @param userId
     */
    @Update("delete from shopping_cart where user_id = #{userId}")
    void cleanCart(Long userId);

    /**
     * 将单项从购物车移除
     * @param cart
     */
    @Delete("delete from shopping_cart where id = #{id} and user_id = #{userId}")
    void sub(ShoppingCart cart);
}
