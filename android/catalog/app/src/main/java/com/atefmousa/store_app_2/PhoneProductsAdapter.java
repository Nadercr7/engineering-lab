package com.atefmousa.store_app_2;

final class PhoneProductsAdapter extends TvProductsAdapter {
    PhoneProductsAdapter(PhoneClass[] phones) {
        super(phones);
    }

    @Override
    protected int rowLayout() {
        return R.layout.single_phone_design;
    }
}
