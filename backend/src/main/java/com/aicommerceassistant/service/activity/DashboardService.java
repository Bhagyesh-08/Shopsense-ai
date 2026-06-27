package com.aicommerceassistant.service.activity;

import com.aicommerceassistant.dto.activity.UserDashboardResponse;
import com.aicommerceassistant.security.UserPrincipal;

public interface DashboardService {

    UserDashboardResponse getDashboard(UserPrincipal principal);
}