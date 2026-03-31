package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.un3;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ModuleInstallStatusUpdate extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleInstallStatusUpdate> CREATOR = new un3();
    private final int m;
    private final int n;
    private final Long o;
    private final Long p;
    private final int q;
    private final a r;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a {
        private final long a;
        private final long b;

        a(long j, long j2) {
            x42.o(j2);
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

    public int m0() {
        return this.q;
    }

    public int n0() {
        return this.n;
    }

    public int o0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a2 = pi2.a(parcel);
        pi2.l(parcel, 1, o0());
        pi2.l(parcel, 2, n0());
        pi2.p(parcel, 3, this.o, false);
        pi2.p(parcel, 4, this.p, false);
        pi2.l(parcel, 5, m0());
        pi2.b(parcel, a2);
    }
}
