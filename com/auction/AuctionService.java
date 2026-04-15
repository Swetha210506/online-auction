package com.auction;

import java.util.*;

public class AuctionService {
    private List<Bid> bids = new ArrayList<>();

    public void placeBid(String bidder, double amount) {
        bids.add(new Bid(bidder, amount));
    }

    public Bid getHighestBid() {
        Bid highest = bids.get(0);

        for (Bid b : bids) {
            if (b.getAmount() > highest.getAmount()) {
                highest = b;
            }
        }
        return highest;
    }
}