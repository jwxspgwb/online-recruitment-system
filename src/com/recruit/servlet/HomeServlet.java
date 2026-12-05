package com.recruit.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.recruit.dao.JobDao;
import com.recruit.model.Job;

/**
 * 首页：查询热门职位和在招职位总数，转发到 index.jsp 展示。
 */
public class HomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        JobDao jobDao = new JobDao();
        List<Job> hotJobs = jobDao.findHot(8);
        int jobCount = jobDao.countActive();
        request.setAttribute("hotJobs", hotJobs);
        request.setAttribute("jobCount", jobCount);
        request.getRequestDispatcher("home.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
