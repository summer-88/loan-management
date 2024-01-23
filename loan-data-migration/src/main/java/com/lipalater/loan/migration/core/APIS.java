package com.lipalater.loan.migration.core;

public class APIS {

    public static final String MUSONI_DEV_URL_PREFIX = "https://api.demo.irl.musoniservices.com/v1";
    public static final String IDENTIFIER_VALIDATION_LIST_API =
            MUSONI_DEV_URL_PREFIX + "/client-identifier-validation";
    public static final String IDENTIFIER_TYPE_LIST_API =
            MUSONI_DEV_URL_PREFIX + "/client-identifier-type";
    public static final String CLIENT_LIST_API = MUSONI_DEV_URL_PREFIX + "/clients";
    public static final String CLIENT_DETAIL_API = MUSONI_DEV_URL_PREFIX + "/clients/{id}";
    public static final String CLIENT_IDENTIFIERS_API =
            MUSONI_DEV_URL_PREFIX + "/clients/{id}/identifiers";
    public static final String CLIENT_ACCOUNTS_API = MUSONI_DEV_URL_PREFIX + "/clients/{id}/accounts";
    public static final String CLIENT_IMAGES_API = MUSONI_DEV_URL_PREFIX + "/clients/{id}/images";
    public static final String BLACKLIST_API = MUSONI_DEV_URL_PREFIX + "/blacklist";
    public static final String BLACKLIST_DETAIL_API = MUSONI_DEV_URL_PREFIX + "/blacklist/{id}";
    public static final String LOAN_LIST_API = MUSONI_DEV_URL_PREFIX + "/loans";
    public static final String LOAN_DETAIL_API = MUSONI_DEV_URL_PREFIX + "/loans/{id}";
    public static final String LOAN_TRANSACTIONS_API =
            MUSONI_DEV_URL_PREFIX + "/loans/{id}/transactions";
    public static final String LOAN_CHARGES_API = MUSONI_DEV_URL_PREFIX + "/loans/{id}/charges";
    public static final String LOAN_GUARANTORS_API = MUSONI_DEV_URL_PREFIX + "/loans/{id}/guarantors";
    public static final String LOAN_COLLATERALS_API =
            MUSONI_DEV_URL_PREFIX + "/loans/{id}/collaterals";
    public static final String SAVINGSACCOUNTS_LIST_API = MUSONI_DEV_URL_PREFIX + "/savingsaccounts";
    public static final String SAVINGSACCOUNTS_DETAIL_API =
            MUSONI_DEV_URL_PREFIX + "/savingsaccounts/{id}";
    public static final String SAVINGSACCOUNTS_TRANSACTIONS_API =
            MUSONI_DEV_URL_PREFIX + "/savingsaccounts/{id}?associations=transactions";
    public static final String SAVINGSACCOUNTS_CHARGES_API =
            MUSONI_DEV_URL_PREFIX + "/savingsaccounts/{id}?associations=charges";
    public static final String SHARE_PRODUCT_LIST_API = MUSONI_DEV_URL_PREFIX + "/products/share";
    public static final String SHARE_ACCOUNTS_LIST_API = MUSONI_DEV_URL_PREFIX + "/accounts/share";
    public static final String STANDINGINSTRUCTIONS_API =
            MUSONI_DEV_URL_PREFIX + "/standinginstructions";
    public static final String ACCOUNTTRANSFERS_API = MUSONI_DEV_URL_PREFIX + "/accounttransfers";
    public static final String GROUP_LIST_API = MUSONI_DEV_URL_PREFIX + "/groups";
    public static final String ROLE_LIST_API = MUSONI_DEV_URL_PREFIX + "/roles";
    public static final String USER_LIST_API = MUSONI_DEV_URL_PREFIX + "/users";
    public static final String USER_DETAIL_API = MUSONI_DEV_URL_PREFIX + "/users/{id}";
    public static final String OFFICE_LIST_API = MUSONI_DEV_URL_PREFIX + "/offices";
    public static final String OFFICE_DETAIL_API = MUSONI_DEV_URL_PREFIX + "/offices/{id}";
    public static final String STAFF_LIST_API = MUSONI_DEV_URL_PREFIX + "/staff";
    public static final String FIXEDDEPOSITACCOUNTS_LIST_API =
            MUSONI_DEV_URL_PREFIX + "/fixeddepositaccounts";
    public static final String RECURRINGDEPOSITACCOUNTS_LIST_API =
            MUSONI_DEV_URL_PREFIX + "/recurringdepositaccounts";
    public static final String SAVINGSPRODUCTS_LIST_API = MUSONI_DEV_URL_PREFIX + "/savingsproducts";
    public static final String GLACCOUNTS_LIST_API = MUSONI_DEV_URL_PREFIX + "/glaccounts";
    public static final String GLACCOUNTS_DETAIL_API = MUSONI_DEV_URL_PREFIX + "/glaccounts/{id}";
    public static final String CENTERS_LIST_API = MUSONI_DEV_URL_PREFIX + "/centers";
    public static final String CHARGES_LIST_API = MUSONI_DEV_URL_PREFIX + "/charges";
    public static final String FUNDS_LIST_API = MUSONI_DEV_URL_PREFIX + "/funds";
    public static final String LOAN_PRODUCTS_LIST_API = MUSONI_DEV_URL_PREFIX + "/loanproducts";
    public static final String LOAN_PRODUCTS_DETAIL_API = MUSONI_DEV_URL_PREFIX + "/loanproducts/{id}";
}
