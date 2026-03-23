package defpackage;

import android.content.Context;
import android.content.Intent;
import defpackage.j3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class q3 extends j3 {
    @Override // defpackage.j3
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, String str) {
        v11.e(context, "context");
        v11.e(str, "input");
        return p3.a.a(new String[]{str});
    }

    @Override // defpackage.j3
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public j3.a b(Context context, String str) {
        v11.e(context, "context");
        v11.e(str, "input");
        if (c70.a(context, str) == 0) {
            return new j3.a(Boolean.TRUE);
        }
        return null;
    }

    @Override // defpackage.j3
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Boolean c(int i, Intent intent) {
        if (intent == null || i != -1) {
            return Boolean.FALSE;
        }
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        boolean z = false;
        if (intArrayExtra != null) {
            int length = intArrayExtra.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (intArrayExtra[i2] == 0) {
                    z = true;
                    break;
                }
                i2++;
            }
        }
        return Boolean.valueOf(z);
    }
}
