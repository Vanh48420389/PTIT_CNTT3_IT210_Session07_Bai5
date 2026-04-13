package org.example.it210_session07.Bai5.model;

import java.util.List;

public class Combo {
    private String comboName;
    private List<String> itemList;
    private String bannerName;

    public Combo() {

    }

    public void setComboName(String comboName) {
        this.comboName = comboName;
    }

    public void setItemList(List<String> itemList) {
        this.itemList = itemList;
    }

    public void setBannerName(String bannerName) {
        this.bannerName = bannerName;
    }

    public Combo(String comboName, List<String> itemList, String bannerName) {
        this.comboName = comboName;
        this.itemList = itemList;
        this.bannerName = bannerName;
    }

    public String getComboName() {
        return comboName;
    }

    public List<String> getItemList() {
        return itemList;
    }

    public String getBannerName() {
        return bannerName;
    }
}
