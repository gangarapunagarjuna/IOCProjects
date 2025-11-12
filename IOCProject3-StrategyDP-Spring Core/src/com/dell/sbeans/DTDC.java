package com.dell.sbeans;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

//@Component("courier")
@Lazy(true)
public final class DTDC implements ICourier {
	
	
	public DTDC() {
		
		System.out.println("DTDC.DTDC()");
	}

	@Override
	public String deliver(int oid) {
		
		return oid+"order items are kept for delivery by DTDC";
	}

}
