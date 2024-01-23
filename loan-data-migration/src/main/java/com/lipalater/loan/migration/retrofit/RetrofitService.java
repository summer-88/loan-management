package com.lipalater.loan.migration.retrofit;

import com.github.lianjiatech.retrofit.spring.boot.core.RetrofitClient;
import com.github.lianjiatech.retrofit.spring.boot.interceptor.Intercept;
import com.lipalater.loan.migration.core.APIS;
import com.lipalater.loan.migration.intercept.SimpleInterceptor;
import org.springframework.stereotype.Component;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

@Component
@RetrofitClient(baseUrl = APIS.MUSONI_DEV_URL_PREFIX, sourceOkHttpClient = "simple")
@Intercept(handler = SimpleInterceptor.class)
public interface RetrofitService {

    @GET(APIS.IDENTIFIER_VALIDATION_LIST_API)
    String queryClientIdentifierValidationList();

    @GET(APIS.IDENTIFIER_TYPE_LIST_API)
    String queryClientIdentifierTypeList();

    @GET(APIS.CLIENT_LIST_API)
    String queryClientList(@Query("offset") int offset, @Query("limit") int limit);

    @GET(APIS.CLIENT_DETAIL_API)
    String queryClientDetail(@Path("id") int id);

    @GET(APIS.CLIENT_IDENTIFIERS_API)
    String queryClientIdentifiers(@Path("id") int id);

    @GET(APIS.CLIENT_ACCOUNTS_API)
    String queryClientAccounts(@Path("id") int id);

    @GET(APIS.CLIENT_IMAGES_API)
    String queryClientImages(@Path("id") int id);

    @GET(APIS.BLACKLIST_API)
    String queryBlacklist(@Query("offset") int offset, @Query("limit") int limit);

    @GET(APIS.BLACKLIST_DETAIL_API)
    String queryBlacklistDetail(@Path("id") int id);

    @GET(APIS.LOAN_LIST_API)
    String queryLoanList(@Query("offset") int offset, @Query("limit") int limit);

    @GET(APIS.LOAN_DETAIL_API)
    String queryLoanDetail(@Path("id") int id);

    @GET(APIS.LOAN_TRANSACTIONS_API)
    String queryLoanTransactions(@Path("id") int id);

    @GET(APIS.LOAN_CHARGES_API)
    String queryLoanCharges(@Path("id") int id);

    @GET(APIS.LOAN_GUARANTORS_API)
    String queryLoanGuarantors(@Path("id") int id);

    @GET(APIS.LOAN_COLLATERALS_API)
    String queryLoanCollaterals(@Path("id") int id);

    @GET(APIS.SAVINGSACCOUNTS_LIST_API)
    String querySavingsAccountsList(@Query("offset") int offset, @Query("limit") int limit);

    @GET(APIS.SAVINGSACCOUNTS_DETAIL_API)
    String querySavingsAccountsDetail(@Path("id") int id);

    @GET(APIS.SAVINGSACCOUNTS_TRANSACTIONS_API)
    String querySavingsAccountsTransactions(@Path("id") int id);

    @GET(APIS.SAVINGSACCOUNTS_CHARGES_API)
    String querySavingsAccountsCharges(@Path("id") int id);

    @GET(APIS.STANDINGINSTRUCTIONS_API)
    String queryStandinginstructionsList();

    @GET(APIS.ACCOUNTTRANSFERS_API)
    String queryAccounttransfersList(@Query("offset") int offset, @Query("limit") int limit);

    @GET(APIS.SHARE_PRODUCT_LIST_API)
    String queryShareProductList();

    @GET(APIS.SHARE_ACCOUNTS_LIST_API)
    String queryShareAccountsList();

    @GET(APIS.GROUP_LIST_API)
    String queryGroupList();

    @GET(APIS.ROLE_LIST_API)
    String queryRoleList();

    @GET(APIS.USER_LIST_API)
    String queryUserList();

    @GET(APIS.USER_DETAIL_API)
    String queryUserDetail(@Path("id") int id);

    @GET(APIS.OFFICE_LIST_API)
    String queryOfficeList();

    @GET(APIS.OFFICE_DETAIL_API)
    String queryOfficeDetail(@Path("id") int id);

    @GET(APIS.STAFF_LIST_API)
    String queryStaffList();

    @GET(APIS.FIXEDDEPOSITACCOUNTS_LIST_API)
    String queryFixeddepositaccountsList();

    @GET(APIS.RECURRINGDEPOSITACCOUNTS_LIST_API)
    String queryRecurringdepositaccountsList();

    @GET(APIS.SAVINGSPRODUCTS_LIST_API)
    String querySavingsproductsList();

    @GET(APIS.GLACCOUNTS_LIST_API)
    String queryGlaccountsList(@Query("offset") int offset, @Query("limit") int limit);

    @GET(APIS.GLACCOUNTS_DETAIL_API)
    String queryGlaccountsDetail(@Path("id") int id);

    @GET(APIS.CENTERS_LIST_API)
    String queryCentersList();

    @GET(APIS.CHARGES_LIST_API)
    String queryChargesList(@Query("offset") int offset, @Query("limit") int limit);

    @GET(APIS.FUNDS_LIST_API)
    String queryFundsList();

    @GET(APIS.LOAN_PRODUCTS_LIST_API)
    String queryLoanProductList();

    @GET(APIS.LOAN_PRODUCTS_DETAIL_API)
    String queryLoanProductDetail(@Path("id") int id);
}
