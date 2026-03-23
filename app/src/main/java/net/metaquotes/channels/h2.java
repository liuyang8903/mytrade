package net.metaquotes.channels;

import android.text.TextUtils;
import defpackage.lt1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class h2 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class a {
        public boolean a;
        public lt1 b;

        public a() {
        }
    }

    public lt1 a(String str) {
        return TextUtils.isEmpty(str) ? lt1.ERR_EMPTY : lt1.VALID;
    }

    public a b(String str) {
        a aVar = new a();
        lt1 a2 = a(str);
        aVar.b = a2;
        if (a2 == lt1.VALID) {
            aVar.a = true;
        }
        return aVar;
    }
}
