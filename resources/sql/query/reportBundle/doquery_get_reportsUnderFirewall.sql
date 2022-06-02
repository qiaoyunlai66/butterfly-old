select * from ph_drq_report where id in (

    select item_id from ph_group_item where group_id = (
        select id from ph_group where natural_id ='PH_SYS_REPORT_BUNDLE_FirewallHealth'
    )
);