package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class qn0 extends ml1 {
    public qn0() {
        super(false);
    }

    @Override // defpackage.ml1
    public String b() {
        return "float";
    }

    @Override // defpackage.ml1
    public /* bridge */ /* synthetic */ void h(Bundle bundle, String str, Object obj) {
        m(bundle, str, ((Number) obj).floatValue());
    }

    @Override // defpackage.ml1
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public Float a(Bundle bundle, String str) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        return Float.valueOf(l82.h(l82.a(bundle), str));
    }

    @Override // defpackage.ml1
    public Float l(String str) {
        v11.e(str, "value");
        return Float.valueOf(Float.parseFloat(str));
    }

    public void m(Bundle bundle, String str, float f) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        w82.e(w82.a(bundle), str, f);
    }
}
