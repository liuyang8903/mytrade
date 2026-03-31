package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import java.util.Locale;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class WebImage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WebImage> CREATOR = new c();
    final int m;
    private final Uri n;
    private final int o;
    private final int p;

    WebImage(int i, Uri uri, int i2, int i3) {
        this.m = i;
        this.n = uri;
        this.o = i2;
        this.p = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (rx1.a(this.n, webImage.n) && this.o == webImage.o && this.p == webImage.p) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return rx1.b(this.n, Integer.valueOf(this.o), Integer.valueOf(this.p));
    }

    public int m0() {
        return this.p;
    }

    public Uri n0() {
        return this.n;
    }

    public int o0() {
        return this.o;
    }

    public String toString() {
        return String.format(Locale.US, "Image %dx%d %s", Integer.valueOf(this.o), Integer.valueOf(this.p), this.n.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2 = this.m;
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, i2);
        pi2.r(parcel, 2, n0(), i, false);
        pi2.l(parcel, 3, o0());
        pi2.l(parcel, 4, m0());
        pi2.b(parcel, a);
    }
}
