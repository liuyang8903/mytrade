package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import defpackage.z72;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.a {
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new b();
    final int m;
    private final HashMap n = new HashMap();
    private final SparseArray o = new SparseArray();

    StringToIntConverter(int i, ArrayList arrayList) {
        this.m = i;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zac zacVar = (zac) arrayList.get(i2);
            c0(zacVar.n, zacVar.o);
        }
    }

    public StringToIntConverter c0(String str, int i) {
        this.n.put(str, Integer.valueOf(i));
        this.o.put(i, str);
        return this;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.a
    public final /* bridge */ /* synthetic */ Object v(Object obj) {
        String str = (String) this.o.get(((Integer) obj).intValue());
        return (str == null && this.n.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.m;
        int a = z72.a(parcel);
        z72.l(parcel, 1, i2);
        ArrayList arrayList = new ArrayList();
        for (String str : this.n.keySet()) {
            arrayList.add(new zac(str, ((Integer) this.n.get(str)).intValue()));
        }
        z72.x(parcel, 2, arrayList, false);
        z72.b(parcel, a);
    }
}
