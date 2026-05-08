package com.longmao.league.application;

import com.longmao.league.domain.MasterDataRecord;
import com.longmao.league.domain.ProductRecord;
import com.longmao.league.domain.SeasonRecord;
import com.longmao.league.domain.UserAccount;
import com.longmao.league.domain.VenueBookingRecord;
import com.longmao.league.domain.OrderStatus;
import com.longmao.league.domain.ReviewVisibility;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryLeagueStore {
    public final Map<String, MasterDataRecord> masterData = new ConcurrentHashMap<>();
    public final Map<String, SeasonRecord> seasons = new ConcurrentHashMap<>();
    public final Map<String, VenueBookingRecord> venueBookings = new ConcurrentHashMap<>();
    public final Map<String, ProductRecord> products = new ConcurrentHashMap<>();
    public final Map<String, InventoryOrderRecord> orders = new ConcurrentHashMap<>();
    public final Map<String, ReviewRecord> reviews = new ConcurrentHashMap<>();
    public final Map<String, UserAccount> users = new ConcurrentHashMap<>();
    public final List<ExportTaskRecord> exports = new ArrayList<>();
    public final List<BackupDrillRecord> backupDrills = new ArrayList<>();
}
