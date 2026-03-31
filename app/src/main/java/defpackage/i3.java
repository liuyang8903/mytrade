package defpackage;

import android.content.Context;
import android.content.Intent;
import defpackage.c3;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class i3 extends c3 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final Intent a(String[] strArr) {
            k61.e(strArr, "input");
            Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
            k61.d(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
            return putExtra;
        }

        private a() {
        }
    }

    @Override // defpackage.c3
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, String[] strArr) {
        k61.e(context, "context");
        k61.e(strArr, "input");
        return a.a(strArr);
    }

    @Override // defpackage.c3
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public c3.a b(Context context, String[] strArr) {
        k61.e(context, "context");
        k61.e(strArr, "input");
        if (strArr.length == 0) {
            return new c3.a(lh1.h());
        }
        for (String str : strArr) {
            if (i80.a(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(jc2.a(lh1.e(strArr.length), 16));
        for (String str2 : strArr) {
            i12 a2 = f53.a(str2, Boolean.TRUE);
            linkedHashMap.put(a2.c(), a2.d());
        }
        return new c3.a(linkedHashMap);
    }

    @Override // defpackage.c3
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map c(int i, Intent intent) {
        if (i != -1) {
            return lh1.h();
        }
        if (intent == null) {
            return lh1.h();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return lh1.h();
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i2 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i2 == 0));
        }
        return lh1.o(j20.B0(f8.M(stringArrayExtra), arrayList));
    }
}
