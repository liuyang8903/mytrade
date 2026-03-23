package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class mt0 {
    public void a(Context context, t3 t3Var, f52 f52Var) {
        Intent newChooseAccountIntent;
        if (Build.VERSION.SDK_INT >= 23) {
            newChooseAccountIntent = AccountManager.newChooseAccountIntent(null, null, new String[]{"com.google"}, null, null, null, null);
            if (newChooseAccountIntent != null) {
                t3Var.a(newChooseAccountIntent);
            } else {
                b(context, f52Var);
            }
        }
    }

    public void b(Context context, f52 f52Var) {
        try {
            Account[] accountsByType = AccountManager.get(context).getAccountsByType("com.google");
            ArrayList arrayList = new ArrayList();
            if (accountsByType != null) {
                for (Account account : accountsByType) {
                    arrayList.add(account.name);
                }
            }
            f52Var.a(arrayList);
        } catch (Exception e) {
            f52Var.b(e);
        }
    }
}
