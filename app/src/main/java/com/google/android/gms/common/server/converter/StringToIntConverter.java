package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import defpackage.pi2;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
            m0(zacVar.n, zacVar.o);
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.a
    public final /* bridge */ /* synthetic */ Object B(Object obj) {
        String str = (String) this.o.get(((Integer) obj).intValue());
        return (str == null && this.n.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    public StringToIntConverter m0(String str, int i) {
        this.n.put(str, Integer.valueOf(i));
        this.o.put(i, str);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.m;
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, i2);
        ArrayList arrayList = new ArrayList();
        for (String str : this.n.keySet()) {
            arrayList.add(new zac(str, ((Integer) this.n.get(str)).intValue()));
        }
        pi2.x(parcel, 2, arrayList, false);
        pi2.b(parcel, a);
    }
}
