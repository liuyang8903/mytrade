package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new a();
    private final Calendar m;
    final int n;
    final int o;
    final int p;
    final int q;
    final long r;
    private String s;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Month createFromParcel(Parcel parcel) {
            return Month.b(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Month[] newArray(int i) {
            return new Month[i];
        }
    }

    private Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar f = p.f(calendar);
        this.m = f;
        this.n = f.get(2);
        this.o = f.get(1);
        this.p = f.getMaximum(7);
        this.q = f.getActualMaximum(5);
        this.r = f.getTimeInMillis();
    }

    static Month b(int i, int i2) {
        Calendar r = p.r();
        r.set(1, i);
        r.set(2, i2);
        return new Month(r);
    }

    static Month c(long j) {
        Calendar r = p.r();
        r.setTimeInMillis(j);
        return new Month(r);
    }

    static Month e() {
        return new Month(p.p());
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Month month) {
        return this.m.compareTo(month.m);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.n == month.n && this.o == month.o;
    }

    int f(int i) {
        int i2 = this.m.get(7);
        if (i <= 0) {
            i = this.m.getFirstDayOfWeek();
        }
        int i3 = i2 - i;
        return i3 < 0 ? i3 + this.p : i3;
    }

    long g(int i) {
        Calendar f = p.f(this.m);
        f.set(5, i);
        return f.getTimeInMillis();
    }

    int h(long j) {
        Calendar f = p.f(this.m);
        f.setTimeInMillis(j);
        return f.get(5);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.n), Integer.valueOf(this.o)});
    }

    String i() {
        if (this.s == null) {
            this.s = f.l(this.m.getTimeInMillis());
        }
        return this.s;
    }

    long j() {
        return this.m.getTimeInMillis();
    }

    Month k(int i) {
        Calendar f = p.f(this.m);
        f.add(2, i);
        return new Month(f);
    }

    int l(Month month) {
        if (this.m instanceof GregorianCalendar) {
            return ((month.o - this.o) * 12) + (month.n - this.n);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o);
        parcel.writeInt(this.n);
    }
}
