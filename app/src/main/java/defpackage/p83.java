package defpackage;

import com.google.android.gms.common.Feature;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class p83 extends UnsupportedOperationException {
    private final Feature m;

    public p83(Feature feature) {
        this.m = feature;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.m));
    }
}
