package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zzlc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzlc> CREATOR = new h9();
    public final int m;
    public final String n;
    public final long o;
    public final Long p;
    public final String q;
    public final String r;
    public final Double s;

    zzlc(int i, String str, long j, Long l, Float f, String str2, String str3, Double d) {
        this.m = i;
        this.n = str;
        this.o = j;
        this.p = l;
        if (i == 1) {
            this.s = f != null ? Double.valueOf(f.doubleValue()) : null;
        } else {
            this.s = d;
        }
        this.q = str2;
        this.r = str3;
    }

    public final Object c0() {
        Long l = this.p;
        if (l != null) {
            return l;
        }
        Double d = this.s;
        if (d != null) {
            return d;
        }
        String str = this.q;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        h9.a(this, parcel, i);
    }

    zzlc(i9 i9Var) {
        this(i9Var.c, i9Var.d, i9Var.e, i9Var.b);
    }

    zzlc(String str, long j, Object obj, String str2) {
        kw1.f(str);
        this.m = 2;
        this.n = str;
        this.o = j;
        this.r = str2;
        if (obj == null) {
            this.p = null;
            this.s = null;
            this.q = null;
            return;
        }
        if (obj instanceof Long) {
            this.p = (Long) obj;
            this.s = null;
            this.q = null;
        } else if (obj instanceof String) {
            this.p = null;
            this.s = null;
            this.q = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.p = null;
                this.s = (Double) obj;
                this.q = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
