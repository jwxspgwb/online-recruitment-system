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
 * 职位列表与信息查询：按关键词、城市、职位类别组合条件搜索职位。
 */
public class JobListServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        String city = request.getParameter("city");
        String category = request.getParameter("category");
        JobDao jobDao = new JobDao();
        List<Job> jobs = jobDao.search(keyword, city, category);
        request.setAttribute("jobs", jobs);
        request.setAttribute("keyword", keyword == null ? "" : keyword);
        request.setAttribute("city", city == null ? "" : city);
        request.setAttribute("category", category == null ? "" : category);
        request.getRequestDispatcher("jobs.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
