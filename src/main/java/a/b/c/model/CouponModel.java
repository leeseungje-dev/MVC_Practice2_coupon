package a.b.c.model;

import java.util.UUID;

public class CouponModel {
	public static String makeCouponNumber() {

		while (true) {
			String couponNumber = UUID.randomUUID().toString();
			// split 은 문자열 배열로 나오는데 String 으로 받으므로 두번째 인덱스를 가져옴
			String normalizedCouponNumber = couponNumber.split("-")[1];

			if (normalizedCouponNumber.matches("[0-9]{4}")) {
				return couponNumber;
			}
		}
	}
}
