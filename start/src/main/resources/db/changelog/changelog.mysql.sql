-- liquibase formatted sql

-- changeset tony:1699609329983-1
CREATE TABLE customer
(
    id               INT AUTO_INCREMENT      NOT NULL,
    account_no       VARCHAR(255)            NULL,
    external_id      VARCHAR(255)            NULL,
    first_name       VARCHAR(255)            NULL,
    middle_name      VARCHAR(255)            NULL,
    last_name        VARCHAR(255)            NULL,
    display_name     VARCHAR(255)            NULL,
    phone_number     VARCHAR(255)            NULL,
    email            VARCHAR(255)            NULL,
    date_of_birth    date                    NULL,
    gender           VARCHAR(255)            NULL,
    marital_status   VARCHAR(255)            NULL,
    status           VARCHAR(255)            NULL,
    customer_type    VARCHAR(255)            NULL,
    country_iso_code VARCHAR(255)            NULL,
    origin_channel   VARCHAR(255)            NULL,
    office_id        INT                     NULL,
    staff_id         INT                     NULL,
    created_at       timestamp DEFAULT NOW() NULL,
    created_by       INT                     NULL,
    updated_at       timestamp DEFAULT NOW() NULL,
    updated_by       INT                     NULL,
    CONSTRAINT PK_CUSTOMER PRIMARY KEY (id)
);

-- changeset tony:1699609329983-2
CREATE TABLE general_ledger_account
(
    id                     INT AUTO_INCREMENT      NOT NULL,
    parent_id              INT                     NULL,
    name                   VARCHAR(255)            NULL,
    name_decorated         VARCHAR(255)            NULL,
    gl_code                VARCHAR(255)            NULL,
    disabled               BIT(1)                  NULL,
    manual_entries_allowed BIT(1)                  NULL,
    account_type           VARCHAR(32)             NULL,
    account_usage          VARCHAR(32)             NULL,
    `description`          VARCHAR(255)            NULL,
    reconciliation_enabled BIT(1)                  NULL,
    external_id            VARCHAR(255)            NULL,
    created_at             timestamp DEFAULT NOW() NULL,
    created_by             INT                     NULL,
    updated_at             timestamp DEFAULT NOW() NULL,
    updated_by             INT                     NULL,
    CONSTRAINT PK_GENERAL_LEDGER_ACCOUNT PRIMARY KEY (id)
);

-- changeset tony:1699609329983-3
CREATE TABLE global_operation_log
(
    id               INT AUTO_INCREMENT NOT NULL,
    global_unique_no VARCHAR(255)       NOT NULL,
    request_params   VARCHAR(255)       NULL,
    operation_type   VARCHAR(255)       NULL,
    operator_id      INT                NULL,
    operator_ip      VARCHAR(255)       NULL,
    requested_at     timestamp          NULL,
    response_at      timestamp          NULL,
    CONSTRAINT PK_GLOBAL_OPERATION_LOG PRIMARY KEY (id)
);

-- changeset tony:1699609329983-4
CREATE TABLE journal_entries
(
    id                  INT AUTO_INCREMENT      NOT NULL,
    office_id           INT                     NULL,
    gl_account_id       INT                     NULL,
    gl_account_code     VARCHAR(255)            NULL,
    gl_account_name     VARCHAR(255)            NULL,
    gl_account_type     VARCHAR(32)             NULL,
    transaction_date    date                    NULL,
    journal_entryt_type VARCHAR(32)             NULL,
    amount              DECIMAL(16, 6)          NULL,
    currency            VARCHAR(255)            NULL,
    transaction_id      VARCHAR(255)            NULL,
    manual_entry        BIT(1)    DEFAULT 0     NULL,
    entity_type         VARCHAR(32)             NULL,
    entity_id           INT                     NULL,
    created_by_user_id  INT                     NULL,
    created_date        date                    NULL,
    reversed            BIT(1)    DEFAULT 0     NULL,
    is_reconciled       BIT(1)    DEFAULT 0     NULL,
    gl_closure_id       INT                     NULL,
    created_at          timestamp DEFAULT NOW() NULL,
    created_by          INT                     NULL,
    updated_at          timestamp DEFAULT NOW() NULL,
    updated_by          INT                     NULL,
    CONSTRAINT PK_JOURNAL_ENTRIES PRIMARY KEY (id)
);

-- changeset tony:1699609329983-5
CREATE TABLE loan
(
    id                                          INT AUTO_INCREMENT      NOT NULL,
    loan_type                                   VARCHAR(32)             NOT NULL,
    product_id                                  INT                     NOT NULL,
    client_id                                   INT                     NULL,
    group_id                                    INT                     NULL,
    calendar_id                                 INT                     NULL,
    sync_disbursement_with_meeting              BIT(1)                  NULL,
    principal                                   DECIMAL(16, 6)          NOT NULL,
    loan_term_frequency                         INT                     NOT NULL,
    loan_term_frequency_type                    VARCHAR(32)             NOT NULL,
    number_of_repayments                        INT                     NOT NULL,
    repayment_every                             INT                     NOT NULL,
    repayment_frequency_type                    VARCHAR(32)             NOT NULL,
    repayment_frequency_nth_day_type            VARCHAR(32)             NULL,
    repayment_frequency_day_of_week_type        VARCHAR(32)             NULL,
    interest_type                               VARCHAR(32)             NOT NULL,
    interest_calculation_period_type            VARCHAR(64)             NULL,
    amortization_type                           VARCHAR(32)             NOT NULL,
    transaction_processing_strategy_id          VARCHAR(128)            NOT NULL,
    expected_disbursement_date                  date                    NOT NULL,
    submitted_on_date                           date                    NOT NULL,
    submitted_on_note                           VARCHAR(512)            NULL,
    repayments_starting_from_date               date                    NULL,
    grace_on_principal_payment                  INT                     NULL,
    grace_on_interest_payment                   INT                     NULL,
    grace_on_interest_charged                   INT                     NULL,
    fund_id                                     INT                     NULL,
    office_id                                   INT                     NULL,
    loan_officer_id                             INT                     NULL,
    loan_purpose_id                             INT                     NULL,
    link_account_id                             INT                     NULL,
    account_no                                  VARCHAR(64)             NULL,
    external_id                                 VARCHAR(128)            NULL,
    allow_partial_period_interest_calculation   BIT(1)    DEFAULT 0     NOT NULL,
    create_standing_instruction_at_disbursement BIT(1)    DEFAULT 0     NOT NULL,
    status                                      VARCHAR(64)             NOT NULL,
    disbursement_date                           date                    NULL,
    created_at                                  timestamp DEFAULT NOW() NOT NULL,
    created_by                                  INT                     NULL,
    updated_at                                  timestamp DEFAULT NOW() NOT NULL,
    updated_by                                  INT                     NULL,
    CONSTRAINT PK_LOAN PRIMARY KEY (id)
);

-- changeset tony:1699609329983-6
CREATE TABLE loan_charge
(
    id                      INT AUTO_INCREMENT      NOT NULL,
    loan_id                 INT                     NOT NULL,
    charge_id               INT                     NOT NULL,
    amount                  DECIMAL(16, 6)          NULL,
    charge_time_type        VARCHAR(64)             NULL,
    charge_calculation_type VARCHAR(128)            NULL,
    due_date                date                    NULL,
    created_at              timestamp DEFAULT NOW() NOT NULL,
    created_by              INT                     NULL,
    updated_at              timestamp DEFAULT NOW() NOT NULL,
    updated_by              INT                     NULL,
    CONSTRAINT PK_LOAN_CHARGE PRIMARY KEY (id)
);

-- changeset tony:1699609329983-7
CREATE TABLE loan_period
(
    id                                   INT AUTO_INCREMENT      NOT NULL,
    loan_id                              INT                     NOT NULL,
    period INT NOT NULL,
    from_date                            date                    NULL,
    due_date                             date                    NULL,
    complete                             BIT(1)                  NULL,
    days_in_period                       INT                     NULL,
    principal_original_due               DECIMAL(16, 6)          NULL,
    principal_due                        DECIMAL(16, 6)          NULL,
    principal_paid                       DECIMAL(16, 6)          NULL,
    principal_written_off                DECIMAL(16, 6)          NULL,
    principal_outstanding                DECIMAL(16, 6)          NULL,
    principal_loan_balance_outstanding   DECIMAL(16, 6)          NULL,
    interest_original_due                DECIMAL(16, 6)          NULL,
    interest_due                         DECIMAL(16, 6)          NULL,
    interest_paid                        DECIMAL(16, 6)          NULL,
    interest_waived                      DECIMAL(16, 6)          NULL,
    interest_written_off                 DECIMAL(16, 6)          NULL,
    interest_outstanding                 DECIMAL(16, 6)          NULL,
    fee_charges_due                      DECIMAL(16, 6)          NULL,
    fee_charges_paid                     DECIMAL(16, 6)          NULL,
    fee_charges_waived                   DECIMAL(16, 6)          NULL,
    fee_charges_written_off              DECIMAL(16, 6)          NULL,
    fee_charges_outstanding              DECIMAL(16, 6)          NULL,
    penalty_charges_due                  DECIMAL(16, 6)          NULL,
    penalty_charges_paid                 DECIMAL(16, 6)          NULL,
    penalty_charges_waived               DECIMAL(16, 6)          NULL,
    penalty_charges_written_off          DECIMAL(16, 6)          NULL,
    penalty_charges_outstanding          DECIMAL(16, 6)          NULL,
    total_original_due_for_period        DECIMAL(16, 6)          NULL,
    total_due_for_period                 DECIMAL(16, 6)          NULL,
    total_paid_for_period                DECIMAL(16, 6)          NULL,
    total_paid_in_advance_for_period     DECIMAL(16, 6)          NULL,
    total_paid_late_for_period           DECIMAL(16, 6)          NULL,
    total_waived_for_period              DECIMAL(16, 6)          NULL,
    total_written_off_for_period         DECIMAL(16, 6)          NULL,
    total_outstanding_for_period         DECIMAL(16, 6)          NULL,
    total_overdue                        DECIMAL(16, 6)          NULL,
    total_actual_cost_of_loan_for_period DECIMAL(16, 6)          NULL,
    total_installment_amount_for_period  DECIMAL(16, 6)          NULL,
    modified_by_holiday                  DECIMAL(16, 6)          NULL,
    created_at                           timestamp DEFAULT NOW() NOT NULL,
    created_by                           INT                     NULL,
    updated_at                           timestamp               NOT NULL,
    updated_by                           INT                     NULL,
    CONSTRAINT PK_LOAN_PERIOD PRIMARY KEY (id)
);

-- changeset tony:1699609329983-8
CREATE TABLE loan_product
(
    id                                            INT AUTO_INCREMENT          NOT NULL,
    name                                          VARCHAR(128)                NOT NULL,
    short_name                                    VARCHAR(32)                 NOT NULL,
    `description`                                 VARCHAR(512)                NULL,
    product_group_id                              INT                         NULL,
    fund_id                                       INT                         NULL,
    currency_code                                 VARCHAR(8)                  NOT NULL,
    digits_after_decimal                          INT                         NOT NULL,
    in_multiples_of                               INT                         NULL,
    installment_amount_in_multiples_of            INT                         NOT NULL,
    principal                                     DECIMAL(16, 6)              NULL,
    min_principal                                 DECIMAL(16, 6)              NULL,
    max_principal                                 DECIMAL(16, 6)              NULL,
    number_of_repayments                          INT                         NOT NULL,
    min_number_of_repayments                      INT                         NULL,
    max_number_of_repayments                      INT                         NULL,
    repayment_every                               INT                         NOT NULL,
    repayment_frequency_type                      VARCHAR(16)                 NOT NULL,
    is_linked_to_floating_interest_rates          BIT(1)      DEFAULT 0       NULL,
    interest_rate_per_period                      DECIMAL(10, 6)              NULL,
    min_interest_rate_per_period                  DECIMAL(10, 6)              NULL,
    max_interest_rate_per_period                  DECIMAL(10, 6)              NULL,
    interest_rate_frequency_type                  VARCHAR(16)                 NULL,
    floating_rates_id                             INT                         NULL,
    interest_rate_differential                    DECIMAL(10, 6)              NULL,
    min_differential_lending_rate                 DECIMAL(10, 6)              NULL,
    max_differential_lending_rate                 DECIMAL(10, 6)              NULL,
    default_differential_lending_rate             DECIMAL(10, 6)              NULL,
    is_floating_interest_rate_calculation_allowed BIT(1)      DEFAULT 0       NULL,
    repay_principal_every                         INT                         NULL,
    repay_interest_every                          INT                         NULL,
    first_repayment_offset_period                 INT                         NULL,
    allow_variable_installments                   BIT(1)      DEFAULT 0       NULL,
    minimum_gap                                   INT                         NULL,
    maximum_gap                                   INT                         NULL,
    grace_on_principal_payment                    INT                         NULL,
    grace_on_interest_payment                     INT                         NULL,
    grace_on_interest_charged                     INT                         NULL,
    grace_on_principal_and_interest_payment       BIT(1)      DEFAULT 0       NULL,
    grace_on_arrears_ageing                       BIT(1)      DEFAULT 0       NULL,
    can_use_for_top_up                            BIT(1)      DEFAULT 0       NULL,
    interest_type                                 VARCHAR(32)                 NOT NULL,
    is_interest_recalculation_enabled             BIT(1)      DEFAULT 0       NULL,
    allow_partial_period_interest_calculation     BIT(1)                      NULL,
    recalculate_interest_on_arrears               BIT(1)      DEFAULT 0       NULL,
    interest_recalculation_compounding_method     VARCHAR(32)                 NULL,
    reschedule_strategy_method                    VARCHAR(64)                 NULL,
    recalculation_rest_frequency_type             VARCHAR(64)                 NULL,
    pre_closure_interest_calculation_strategy     VARCHAR(64)                 NULL,
    in_duplum                                     BIT(1)                      NULL,
    amortization_type                             VARCHAR(32)                 NOT NULL,
    interest_calculation_period_type              VARCHAR(64)                 NOT NULL,
    days_in_year_type                             VARCHAR(32)                 NOT NULL,
    days_in_month_type                            VARCHAR(16)                 NOT NULL,
    transaction_processing_strategy_id            VARCHAR(128)                NOT NULL,
    include_in_borrower_cycle                     BIT(1)      DEFAULT 0       NULL,
    mandatory_guarantee                           DECIMAL(16, 6)              NULL,
    minimum_guarantee_from_own_funds              DECIMAL(16, 6)              NULL,
    minimum_guarantee_from_guarantor              DECIMAL(16, 6)              NULL,
    split_interest_among_guarantors               BIT(1)      DEFAULT 0       NULL,
    can_auto_allocate_overpayments                BIT(1)      DEFAULT 0       NULL,
    auto_disburse                                 BIT(1)      DEFAULT 0       NULL,
    payment_type_id                               INT                         NULL,
    check_number                                  VARCHAR(64)                 NULL,
    receipt_number                                VARCHAR(64)                 NULL,
    restrict_savings_product_id                   INT                         NULL,
    requires_linked_savings_account               BIT(1)                      NULL,
    requires_mandatory_savings                    BIT(1)                      NULL,
    mandatory_savings_method                      VARCHAR(32)                 NULL,
    mandatory_savings_percentage                  DECIMAL(10, 6)              NULL,
    accounting_rule                               VARCHAR(32)                 NULL,
    fund_source_account_id                        INT                         NULL,
    loan_portfolio_account_id                     INT                         NULL,
    transfers_in_suspense_account_id              INT                         NULL,
    interest_on_loan_account_id                   INT                         NULL,
    income_from_fee_account_id                    INT                         NULL,
    income_from_penalty_account_id                INT                         NULL,
    income_from_recovery_account_id               INT                         NULL,
    write_off_account_id                          INT                         NULL,
    overpayment_liability_account_id              INT                         NULL,
    receivable_interest_account_id                INT                         NULL,
    receivable_fee_account_id                     INT                         NULL,
    receivable_penalty_account_id                 INT                         NULL,
    interest_write_off_account_id                 INT                         NULL,
    fee_write_off_account_id                      INT                         NULL,
    penalty_write_off_account_id                  INT                         NULL,
    suspended_interest_income_account_id          INT                         NULL,
    status                                        VARCHAR(32) DEFAULT 'DRAFT' NOT NULL,
    created_at                                    timestamp   DEFAULT NOW()   NOT NULL,
    created_by                                    INT                         NULL,
    updated_at                                    timestamp   DEFAULT NOW()   NOT NULL,
    updated_by                                    INT                         NULL,
    CONSTRAINT PK_LOAN_PRODUCT PRIMARY KEY (id)
);

-- changeset tony:1699609329983-9
CREATE TABLE loan_product_charge
(
    id                  INT AUTO_INCREMENT      NOT NULL,
    name                VARCHAR(255)            NOT NULL,
    charge_applies_to   VARCHAR(255)            NULL,
    charge_type         VARCHAR(128)            NULL,
    amount              DECIMAL(16, 2)          NOT NULL,
    charge_payment_mode VARCHAR(64)             NULL,
    charge_option       VARCHAR(64)             NULL,
    currency_code       VARCHAR(16)             NOT NULL,
    is_penalty          BIT(1)    DEFAULT 0     NOT NULL,
    is_active           BIT(1)    DEFAULT 0     NOT NULL,
    allowed_to_override BIT(1)    DEFAULT 0     NOT NULL,
    min_cap             DECIMAL(16, 2)          NULL,
    max_cap             DECIMAL(16, 2)          NULL,
    created_at          timestamp DEFAULT NOW() NOT NULL,
    created_by          INT                     NULL,
    updated_at          timestamp DEFAULT NOW() NOT NULL,
    updated_by          INT                     NULL,
    CONSTRAINT PK_LOAN_PRODUCT_CHARGE PRIMARY KEY (id)
);

-- changeset tony:1699609329983-10
CREATE TABLE loan_repayment_schedule
(
    id                            INT AUTO_INCREMENT      NOT NULL,
    loan_id                       INT                     NOT NULL,
    currency                      VARCHAR(32)             NULL,
    loan_term_in_days             INT                     NULL,
    total_principal_disbursed     DECIMAL(16, 6)          NULL,
    total_principal_expected      DECIMAL(16, 6)          NULL,
    total_principal_paid          DECIMAL(16, 6)          NULL,
    total_interest_charged        DECIMAL(16, 6)          NULL,
    total_fee_charges_charged     DECIMAL(16, 6)          NULL,
    total_penalty_charges_charged DECIMAL(16, 6)          NULL,
    total_waived                  DECIMAL(16, 6)          NULL,
    total_written_off             DECIMAL(16, 6)          NULL,
    total_repayment_expected      DECIMAL(16, 6)          NULL,
    total_repayment               DECIMAL(16, 6)          NULL,
    total_paid_in_advance         DECIMAL(16, 6)          NULL,
    total_paid_late               DECIMAL(16, 6)          NULL,
    total_outstanding             DECIMAL(16, 6)          NULL,
    internal_rate_of_return       DECIMAL(10, 6)          NULL,
    created_at                    timestamp DEFAULT NOW() NOT NULL,
    updated_at                    timestamp DEFAULT NOW() NOT NULL,
    updated_by                    INT                     NULL,
    created_by                    INT                     NULL,
    CONSTRAINT PK_LOAN_REPAYMENT_SCHEDULE PRIMARY KEY (id)
);

-- changeset tony:1699609329983-11
CREATE TABLE loan_transaction
(
    id                             INT AUTO_INCREMENT      NOT NULL,
    loan_id                        INT                     NOT NULL,
    type                           VARCHAR(128)            NOT NULL,
    type_disbursement              BIT(1)                  NULL,
    type_repayment_at_disbursement BIT(1)                  NULL,
    type_repayment                 BIT(1)                  NULL,
    type_contra                    BIT(1)                  NULL,
    type_waive_interest            BIT(1)                  NULL,
    type_waive_charges             BIT(1)                  NULL,
    type_accrual                   BIT(1)                  NULL,
    type_write_off                 BIT(1)                  NULL,
    type_recovery_repayment        BIT(1)                  NULL,
    type_initiate_transfer         BIT(1)                  NULL,
    type_approve_transfer          BIT(1)                  NULL,
    type_withdraw_transfer         BIT(1)                  NULL,
    type_reject_transfer           BIT(1)                  NULL,
    type_charge_payment            BIT(1)                  NULL,
    type_refund                    BIT(1)                  NULL,
    type_refund_for_active_loans   BIT(1)                  NULL,
    type_suspended_income          BIT(1)                  NULL,
    type_reverse_suspended_income  BIT(1)                  NULL,
    transaction_date               date                    NOT NULL,
    currency                       VARCHAR(32)             NULL,
    amount                         DECIMAL(16, 6)          NOT NULL,
    principal_portion              DECIMAL(16, 6)          NULL,
    interest_portion               DECIMAL(16, 6)          NULL,
    fee_charges_portion            DECIMAL(16, 6)          NULL,
    penalty_charges_portion        DECIMAL(16, 6)          NULL,
    overpayment_portion            DECIMAL(16, 6)          NULL,
    unrecognized_income_portion    DECIMAL(16, 6)          NULL,
    outstanding_loan_balance       DECIMAL(16, 6)          NULL,
    submitted_on_date              date                    NULL,
    manually_reversed              BIT(1)                  NULL,
    is_reversed                    BIT(1)                  NULL,
    is_prepayment                  BIT(1)                  NULL,
    created_at                     timestamp DEFAULT NOW() NOT NULL,
    created_by                     INT                     NULL,
    updated_at                     timestamp DEFAULT NOW() NOT NULL,
    updated_by                     INT                     NULL,
    CONSTRAINT PK_LOAN_TRANSACTION PRIMARY KEY (id)
);

-- changeset tony:1699609329983-12
CREATE TABLE org_currency
(
    id             INT AUTO_INCREMENT      NOT NULL,
    code           VARCHAR(16)             NOT NULL,
    name           VARCHAR(32)             NOT NULL,
    decimal_places INT                     NOT NULL,
    display_symbol VARCHAR(16)             NULL,
    name_code      VARCHAR(64)             NOT NULL,
    display_label  VARCHAR(128)            NOT NULL,
    selected       BIT(1)    DEFAULT 0     NOT NULL,
    created_at     timestamp DEFAULT NOW() NOT NULL,
    created_by     INT                     NULL,
    updated_at     timestamp DEFAULT NOW() NOT NULL,
    updated_by     INT                     NULL,
    CONSTRAINT PK_ORG_CURRENCY PRIMARY KEY (id)
);

-- changeset tony:1699609329983-13
CREATE TABLE org_office
(
    id             INT AUTO_INCREMENT      NOT NULL,
    name           VARCHAR(255)            NOT NULL,
    name_decorated VARCHAR(255)            NULL,
    opening_date   date                    NULL,
    hierarchy      VARCHAR(255)            NULL,
    parent_id      INT                     NULL,
    created_at     timestamp DEFAULT NOW() NULL,
    created_by     INT                     NULL,
    updated_at     timestamp DEFAULT NOW() NULL,
    updated_by     INT                     NULL,
    CONSTRAINT PK_ORG_OFFICE PRIMARY KEY (id)
);

-- changeset tony:1699609329983-14
CREATE TABLE org_role
(
    id            INT AUTO_INCREMENT      NOT NULL,
    name          VARCHAR(255)            NULL,
    `description` VARCHAR(255)            NULL,
    created_at    timestamp DEFAULT NOW() NULL,
    created_by    INT                     NULL,
    updated_at    timestamp DEFAULT NOW() NULL,
    updated_by    INT                     NULL,
    CONSTRAINT PK_ORG_ROLE PRIMARY KEY (id)
);

-- changeset tony:1699609329983-15
CREATE TABLE org_staff
(
    id              INT AUTO_INCREMENT      NOT NULL,
    office_id       INT                     NULL,
    user_id         INT                     NULL,
    first_name      VARCHAR(255)            NULL,
    last_name       VARCHAR(255)            NULL,
    display_name    VARCHAR(255)            NULL,
    phone_number    VARCHAR(255)            NULL,
    external_id     VARCHAR(255)            NULL,
    is_loan_officer BIT(1)                  NULL,
    is_active       BIT(1)                  NULL,
    joining_date    date                    NULL,
    created_at      timestamp DEFAULT NOW() NULL,
    created_by      INT                     NULL,
    updated_at      timestamp DEFAULT NOW() NULL,
    updated_by      INT                     NULL,
    CONSTRAINT PK_ORG_STAFF PRIMARY KEY (id)
);

-- changeset tony:1699609329983-16
CREATE TABLE org_user
(
    id         INT AUTO_INCREMENT      NOT NULL,
    user_name  VARCHAR(255)            NOT NULL,
    first_name VARCHAR(255)            NOT NULL,
    last_name  VARCHAR(255)            NOT NULL,
    email      VARCHAR(255)            NOT NULL,
    password   VARCHAR(255)            NOT NULL,
    status     VARCHAR(255)            NOT NULL,
    office_id  INT                     NOT NULL,
    staff_id   INT                     NULL,
    created_at timestamp DEFAULT NOW() NULL,
    created_by INT                     NULL,
    updated_at timestamp DEFAULT NOW() NULL,
    updated_by INT                     NULL,
    CONSTRAINT PK_ORG_USER PRIMARY KEY (id),
    UNIQUE (email)
);

-- changeset tony:1699609329983-17
CREATE INDEX org_office_parent ON org_office (parent_id);

-- changeset tony:1699609329983-18
CREATE INDEX user_office_id ON org_user (office_id);

-- changeset tony:1699609329983-19
CREATE INDEX user_staff_id ON org_user (staff_id);

-- changeset tony:1699609329983-20
ALTER TABLE org_office
    ADD CONSTRAINT org_office_parent FOREIGN KEY (parent_id) REFERENCES org_office (id) ON UPDATE CASCADE ON DELETE RESTRICT;

-- changeset tony:1699609329983-21
ALTER TABLE org_user
    ADD CONSTRAINT user_office_id FOREIGN KEY (office_id) REFERENCES org_office (id) ON UPDATE RESTRICT ON DELETE RESTRICT;

-- changeset tony:1699609329983-22
ALTER TABLE org_user
    ADD CONSTRAINT user_staff_id FOREIGN KEY (staff_id) REFERENCES org_staff (id) ON UPDATE RESTRICT ON DELETE RESTRICT;

