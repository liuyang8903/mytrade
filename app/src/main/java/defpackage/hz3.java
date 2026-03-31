package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzaw;
import com.google.android.gms.measurement.internal.zzlc;
import com.google.android.gms.measurement.internal.zzq;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class hz3 extends ew3 implements jz3 {
    public hz3() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // defpackage.ew3
    protected final boolean e(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                zzaw zzawVar = (zzaw) fw3.a(parcel, zzaw.CREATOR);
                zzq zzqVar = (zzq) fw3.a(parcel, zzq.CREATOR);
                fw3.c(parcel);
                E(zzawVar, zzqVar);
                parcel2.writeNoException();
                return true;
            case 2:
                zzlc zzlcVar = (zzlc) fw3.a(parcel, zzlc.CREATOR);
                zzq zzqVar2 = (zzq) fw3.a(parcel, zzq.CREATOR);
                fw3.c(parcel);
                L(zzlcVar, zzqVar2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                zzq zzqVar3 = (zzq) fw3.a(parcel, zzq.CREATOR);
                fw3.c(parcel);
                F(zzqVar3);
                parcel2.writeNoException();
                return true;
            case 5:
                zzaw zzawVar2 = (zzaw) fw3.a(parcel, zzaw.CREATOR);
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                fw3.c(parcel);
                K(zzawVar2, readString, readString2);
                parcel2.writeNoException();
                return true;
            case 6:
                zzq zzqVar4 = (zzq) fw3.a(parcel, zzq.CREATOR);
                fw3.c(parcel);
                j(zzqVar4);
                parcel2.writeNoException();
                return true;
            case 7:
                zzq zzqVar5 = (zzq) fw3.a(parcel, zzq.CREATOR);
                boolean g = fw3.g(parcel);
                fw3.c(parcel);
                List o = o(zzqVar5, g);
                parcel2.writeNoException();
                parcel2.writeTypedList(o);
                return true;
            case 9:
                zzaw zzawVar3 = (zzaw) fw3.a(parcel, zzaw.CREATOR);
                String readString3 = parcel.readString();
                fw3.c(parcel);
                byte[] p = p(zzawVar3, readString3);
                parcel2.writeNoException();
                parcel2.writeByteArray(p);
                return true;
            case 10:
                long readLong = parcel.readLong();
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                fw3.c(parcel);
                I(readLong, readString4, readString5, readString6);
                parcel2.writeNoException();
                return true;
            case 11:
                zzq zzqVar6 = (zzq) fw3.a(parcel, zzq.CREATOR);
                fw3.c(parcel);
                String t = t(zzqVar6);
                parcel2.writeNoException();
                parcel2.writeString(t);
                break;
            case 12:
                zzac zzacVar = (zzac) fw3.a(parcel, zzac.CREATOR);
                zzq zzqVar7 = (zzq) fw3.a(parcel, zzq.CREATOR);
                fw3.c(parcel);
                R(zzacVar, zzqVar7);
                parcel2.writeNoException();
                break;
            case 13:
                zzac zzacVar2 = (zzac) fw3.a(parcel, zzac.CREATOR);
                fw3.c(parcel);
                n(zzacVar2);
                parcel2.writeNoException();
                break;
            case 14:
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                boolean g2 = fw3.g(parcel);
                zzq zzqVar8 = (zzq) fw3.a(parcel, zzq.CREATOR);
                fw3.c(parcel);
                List O = O(readString7, readString8, g2, zzqVar8);
                parcel2.writeNoException();
                parcel2.writeTypedList(O);
                break;
            case 15:
                String readString9 = parcel.readString();
                String readString10 = parcel.readString();
                String readString11 = parcel.readString();
                boolean g3 = fw3.g(parcel);
                fw3.c(parcel);
                List m = m(readString9, readString10, readString11, g3);
                parcel2.writeNoException();
                parcel2.writeTypedList(m);
                break;
            case 16:
                String readString12 = parcel.readString();
                String readString13 = parcel.readString();
                zzq zzqVar9 = (zzq) fw3.a(parcel, zzq.CREATOR);
                fw3.c(parcel);
                List G = G(readString12, readString13, zzqVar9);
                parcel2.writeNoException();
                parcel2.writeTypedList(G);
                break;
            case 17:
                String readString14 = parcel.readString();
                String readString15 = parcel.readString();
                String readString16 = parcel.readString();
                fw3.c(parcel);
                List y = y(readString14, readString15, readString16);
                parcel2.writeNoException();
                parcel2.writeTypedList(y);
                break;
            case 18:
                zzq zzqVar10 = (zzq) fw3.a(parcel, zzq.CREATOR);
                fw3.c(parcel);
                Q(zzqVar10);
                parcel2.writeNoException();
                break;
            case 19:
                Bundle bundle = (Bundle) fw3.a(parcel, Bundle.CREATOR);
                zzq zzqVar11 = (zzq) fw3.a(parcel, zzq.CREATOR);
                fw3.c(parcel);
                l(bundle, zzqVar11);
                parcel2.writeNoException();
                break;
            case 20:
                zzq zzqVar12 = (zzq) fw3.a(parcel, zzq.CREATOR);
                fw3.c(parcel);
                N(zzqVar12);
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
