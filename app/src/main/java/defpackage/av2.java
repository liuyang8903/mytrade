package defpackage;

import com.google.android.gms.common.Feature;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class av2 extends UnsupportedOperationException {
    private final Feature m;

    public av2(Feature feature) {
        this.m = feature;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.m));
    }
}
