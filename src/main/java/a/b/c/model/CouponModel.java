package a.b.c.model;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class CouponModel {
	public static Map<String, String> makeCouponNumber() {
		int count = 0;
		while (true) {
			++count;
			Map<String, String> resultMap = new HashMap<String, String>();
			String couponNumber = UUID.randomUUID().toString();
			// split 은 문자열 배열로 나오는데 String 으로 받으므로 두번째 인덱스를 가져옴
			String normalizedCouponNumber = couponNumber.split("-")[1];

			if (normalizedCouponNumber.matches("[0-9]{4}")) {
				resultMap.put("couponNumber", couponNumber);
				resultMap.put("count", String.valueOf(count));
				return resultMap;
			}
		}
	}
}
