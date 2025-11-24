package com.upos.factory;

import com.upos.gateway.*;
import org.springframework.stereotype.Component;

@Component
public class GatewayFactory {

    private final RazorpayAdapter razorpayAdapter;
    private final PaytmAdapter paytmAdapter;
    private final StripeAdapter stripeAdapter;
    private final PayPalAdapter payPalAdapter;

    public GatewayFactory(RazorpayAdapter razorpayAdapter, PaytmAdapter paytmAdapter,
                          StripeAdapter stripeAdapter, PayPalAdapter payPalAdapter) {
        this.razorpayAdapter = razorpayAdapter;
        this.paytmAdapter = paytmAdapter;
        this.stripeAdapter = stripeAdapter;
        this.payPalAdapter = payPalAdapter;
    }

    public GatewayAdapter getGateway(String gatewayName) {
        switch (gatewayName) {
            case "Razorpay":
                return razorpayAdapter;
            case "Paytm":
                return paytmAdapter;
            case "Stripe":
                return stripeAdapter;
            case "PayPal":
                return payPalAdapter;
            default:
                throw new IllegalArgumentException("Unknown gateway: " + gatewayName);
        }
    }
}