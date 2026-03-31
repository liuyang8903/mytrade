package net.metaquotes.channels;

import android.text.TextUtils;
import defpackage.m12;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class i2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class a {
        public boolean a;
        public m12 b;

        public a() {
        }
    }

    public m12 a(String str) {
        return TextUtils.isEmpty(str) ? m12.ERR_EMPTY : m12.VALID;
    }

    public a b(String str) {
        a aVar = new a();
        m12 a2 = a(str);
        aVar.b = a2;
        if (a2 == m12.VALID) {
            aVar.a = true;
        }
        return aVar;
    }
}
