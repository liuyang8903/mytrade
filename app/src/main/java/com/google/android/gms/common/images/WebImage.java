package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.sp1;
import defpackage.z72;
import java.util.Locale;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    public int c0() {
        return this.p;
    }

    public Uri d0() {
        return this.n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (sp1.a(this.n, webImage.n) && this.o == webImage.o && this.p == webImage.p) {
                return true;
            }
        }
        return false;
    }

    public int g0() {
        return this.o;
    }

    public int hashCode() {
        return sp1.b(this.n, Integer.valueOf(this.o), Integer.valueOf(this.p));
    }

    public String toString() {
        return String.format(Locale.US, "Image %dx%d %s", Integer.valueOf(this.o), Integer.valueOf(this.p), this.n.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2 = this.m;
        int a = z72.a(parcel);
        z72.l(parcel, 1, i2);
        z72.r(parcel, 2, d0(), i, false);
        z72.l(parcel, 3, g0());
        z72.l(parcel, 4, c0());
        z72.b(parcel, a);
    }
}
