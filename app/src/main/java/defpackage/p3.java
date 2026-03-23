package defpackage;

import android.content.Context;
import android.content.Intent;
import defpackage.j3;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class p3 extends j3 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final Intent a(String[] strArr) {
            v11.e(strArr, "input");
            Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
            v11.d(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
            return putExtra;
        }

        private a() {
        }
    }

    @Override // defpackage.j3
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, String[] strArr) {
        v11.e(context, "context");
        v11.e(strArr, "input");
        return a.a(strArr);
    }

    @Override // defpackage.j3
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public j3.a b(Context context, String[] strArr) {
        v11.e(context, "context");
        v11.e(strArr, "input");
        if (strArr.length == 0) {
            return new j3.a(dc1.h());
        }
        for (String str : strArr) {
            if (c70.a(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(z22.a(dc1.e(strArr.length), 16));
        for (String str2 : strArr) {
            it1 a2 = ms2.a(str2, Boolean.TRUE);
            linkedHashMap.put(a2.c(), a2.d());
        }
        return new j3.a(linkedHashMap);
    }

    @Override // defpackage.j3
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map c(int i, Intent intent) {
        if (i != -1) {
            return dc1.h();
        }
        if (intent == null) {
            return dc1.h();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return dc1.h();
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i2 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i2 == 0));
        }
        return dc1.m(j10.u0(i8.C(stringArrayExtra), arrayList));
    }
}
