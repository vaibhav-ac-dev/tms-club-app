package com.amazingcode.in.tms.clubmanager.service;

import java.util.List;

import com.amazingcode.in.tms.clubmanager.entity.WeekRoles;
import com.amazingcode.in.tms.clubmanager.response.WeekRoleResponse;

public interface WeekRolesService {

    WeekRoles createWeekRoles(WeekRoles weekRoles);

    WeekRoles updateWeekRoles(String title, WeekRoles weekRoles);

    void deleteWeekRoles(String title);

    WeekRoles getWeekRoles(String title);

    List<WeekRoleResponse> getAllWeekRoles();

    List<WeekRoles> getAllWeekRolesList();

    Integer getCountOfRoles();
}
