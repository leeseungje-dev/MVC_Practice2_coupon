package a.b.c.controller;

import java.io.IOException;
import java.util.Map;

import a.b.c.model.CouponModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(value = "/coupon")
public class CouponController extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Map<String, String> resultMap = CouponModel.makeCouponNumber();
		req.setAttribute("couponNumber", resultMap.get("couponNumber"));
		req.setAttribute("count", resultMap.get("count"));
		req.getRequestDispatcher("/WEB-INF/views/coupon.jsp").forward(req, resp);;
	}
}
