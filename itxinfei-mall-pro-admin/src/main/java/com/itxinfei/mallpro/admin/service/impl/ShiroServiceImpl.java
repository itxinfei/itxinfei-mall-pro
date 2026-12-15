package com.itxinfei.mallpro.admin.service.impl;
import cn.hutool.core.util.StrUtil;
import com.itxinfei.mallpro.admin.common.util.Constant;
import com.itxinfei.mallpro.admin.dao.SysMenuDao;
import com.itxinfei.mallpro.admin.dao.SysUserDao;
import com.itxinfei.mallpro.admin.dao.SysUserTokenDao;
import com.itxinfei.mallpro.admin.entity.SysMenuEntity;
import com.itxinfei.mallpro.admin.entity.SysUserEntity;
import com.itxinfei.mallpro.admin.entity.SysUserTokenEntity;
import com.itxinfei.mallpro.admin.service.ShiroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ShiroServiceImpl implements ShiroService {
    @Autowired
    private SysMenuDao sysMenuDao;
    @Autowired
    private SysUserDao sysUserDao;
    @Autowired
    private SysUserTokenDao sysUserTokenDao;

    @Override
    public Set<String> getUserPermissions(long userId) {
        List<String> permsList;

        //系统管理员，拥有最高权限
        if(userId == Constant.SUPER_ADMIN){
            List<SysMenuEntity> menuList = sysMenuDao.selectList(null);
            permsList = new ArrayList<>(menuList.size());
            for(SysMenuEntity menu : menuList){
                permsList.add(menu.getPerms());
            }
        }else{
            permsList = sysUserDao.queryAllPerms(userId);
        }
        //用户权限列表
        Set<String> permsSet = new HashSet<>();
        for(String perms : permsList){
            if(StrUtil.isBlank(perms)){
                continue;
            }
            permsSet.addAll(Arrays.asList(perms.trim().split(",")));
        }
        return permsSet;
    }

    @Override
    public SysUserTokenEntity queryByToken(String token) {
        return sysUserTokenDao.queryByToken(token);
    }

    @Override
    public SysUserEntity queryUser(Long userId) {
        return sysUserDao.selectById(userId);
    }
}
