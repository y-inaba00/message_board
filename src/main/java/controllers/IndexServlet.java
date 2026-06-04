package controllers;

//データベースから複数にメッセージ情報を取得して一覧表示するサーブレット

import java.io.IOException;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import models.Message;
import utils.DBUtil;

@WebServlet("/index")
public class IndexServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public IndexServlet() {
        super();
    }

//    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        EntityManager em = DBUtil.createEntityManager();
//
//        List<Message> messages = em.createNamedQuery("getAllMessages", Message.class).getResultList();
//        response.getWriter().append(Integer.valueOf(messages.size()).toString());
//
//        em.close();
//    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        EntityManager em = DBUtil.createEntityManager();

        List<Message> messages = em.createNamedQuery("getAllMessages", Message.class).getResultList();
        response.getWriter().append(Integer.valueOf(messages.size()).toString());

        em.close();
        
        request.setAttribute("messages", messages);
        
        //フラッシュメッセージがセッションスコープにセットされていたら
        //リクエストスコープに保存する（セッションスコープからは削除）
        if(request.getSession().getAttribute("flush") != null) {
            request.setAttribute("flush", request.getSession().getAttribute("flush"));
            request.getSession().removeAttribute("flush");
        }
        
        RequestDispatcher rd = request.getRequestDispatcher("WEB-INF/views/messages/index.jsp");
        rd.forward(request, response);
    }

}
