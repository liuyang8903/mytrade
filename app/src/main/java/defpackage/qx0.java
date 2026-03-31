package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class qx0 {
    public void a(Context context, m3 m3Var, af2 af2Var) {
        Intent newChooseAccountIntent = AccountManager.newChooseAccountIntent(null, null, new String[]{"com.google"}, null, null, null, null);
        if (newChooseAccountIntent != null) {
            m3Var.a(newChooseAccountIntent);
        } else {
            b(context, af2Var);
        }
    }

    public void b(Context context, af2 af2Var) {
        try {
            Account[] accountsByType = AccountManager.get(context).getAccountsByType("com.google");
            ArrayList arrayList = new ArrayList();
            if (accountsByType != null) {
                for (Account account : accountsByType) {
                    arrayList.add(account.name);
                }
            }
            af2Var.a(arrayList);
        } catch (Exception e) {
            af2Var.b(e);
        }
    }
}
