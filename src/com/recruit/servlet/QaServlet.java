package com.recruit.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.recruit.dao.JobDao;
import com.recruit.dao.MessageDao;
import com.recruit.model.Job;
import com.recruit.model.Message;
import com.recruit.model.User;

/**
 * 职位问答页（课程要求的 6 类页面之一）：留言/评论功能。
 * GET：展示留言列表，可按职位筛选；未登录也能看。
 * POST action=ask：登录用户针对某个职位提问。
 * POST action=reply：企业账号回复自己发布的职位的留言。
 */
public class QaServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private int parseInt(String s, int def) {
        if (s == null || s.trim().isEmpty()) {
            return def;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int jobId = parseInt(request.getParameter("jobId"), 0);
        MessageDao dao = new MessageDao();
        List<Message> messages = jobId > 0 ? dao.findByJob(jobId) : dao.findAll();
        List<Job> jobs = new JobDao().search("", "", "");
        request.setAttribute("messages", messages);
        request.setAttribute("jobs", jobs);
        request.setAttribute("jobId", jobId);
        request.getRequestDispatcher("qa.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null) {
            response.sendRedirect("login");
            return;
        }
        String action = request.getParameter("action");
        MessageDao dao = new MessageDao();

        if ("ask".equals(action)) {
            int jobId = parseInt(request.getParameter("jobId"), 0);
            String content = request.getParameter("content");
            if (jobId > 0 && content != null && !content.trim().isEmpty()) {
                Message m = new Message();
                m.setJobId(jobId);
                m.setUserId(user.getId());
                String name = user.getRealName();
                m.setUserName(name != null && !name.isEmpty() ? name : user.getUsername());
                m.setContent(content.trim());
                dao.addMessage(m);
            }
            response.sendRedirect("qa?jobId=" + jobId);
            return;
        }

        if ("reply".equals(action)) {
            int messageId = parseInt(request.getParameter("messageId"), 0);
            String reply = request.getParameter("reply");
            Message m = messageId > 0 ? dao.findById(messageId) : null;
            // 只有企业账号、且留言针对的职位是自己发布的，才能回复
            if (m != null && "company".equals(user.getRole()) && m.getCompanyId() == user.getId()
                    && reply != null && !reply.trim().isEmpty()) {
                dao.updateReply(messageId, reply.trim());
            }
            response.sendRedirect("qa?jobId=" + (m == null ? 0 : m.getJobId()));
            return;
        }

        response.sendRedirect("qa");
    }
}
