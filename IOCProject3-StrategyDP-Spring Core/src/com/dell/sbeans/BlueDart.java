package com.dell.sbeans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("bdart")
//@Primary

public final class BlueDart implements ICourier {
	
	public BlueDart() {
		
		System.out.println("BlueDart.BlueDart()");
	}

	@Override
	public String deliver(int oid) {
		
		return oid +" order items are kept for delivery by bluedart";
	}

}
