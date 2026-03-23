package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.q73;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ModuleInstallStatusUpdate extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleInstallStatusUpdate> CREATOR = new q73();
    private final int m;
    private final int n;
    private final Long o;
    private final Long p;
    private final int q;
    private final a r;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a {
        private final long a;
        private final long b;

        a(long j, long j2) {
            kw1.o(j2);
            this.a = j;
            this.b = j2;
        }
    }

    public ModuleInstallStatusUpdate(int i, int i2, Long l, Long l2, int i3) {
        this.m = i;
        this.n = i2;
        this.o = l;
        this.p = l2;
        this.q = i3;
        this.r = (l == null || l2 == null || l2.longValue() == 0) ? null : new a(l.longValue(), l2.longValue());
    }

    public int c0() {
        return this.q;
    }

    public int d0() {
        return this.n;
    }

    public int g0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a2 = z72.a(parcel);
        z72.l(parcel, 1, g0());
        z72.l(parcel, 2, d0());
        z72.p(parcel, 3, this.o, false);
        z72.p(parcel, 4, this.p, false);
        z72.l(parcel, 5, c0());
        z72.b(parcel, a2);
    }
}
