package net.metaquotes.metatrader4.types;

import android.os.Parcel;
import android.os.Parcelable;
import net.metaquotes.metatrader4.tools.MQString;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SymbolsGroupRecord implements Parcelable {
    public static final Parcelable.Creator<SymbolsGroupRecord> CREATOR = new a();
    public final int m;
    public final String n;
    public final String o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SymbolsGroupRecord createFromParcel(Parcel parcel) {
            return new SymbolsGroupRecord(parcel.readInt(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SymbolsGroupRecord[] newArray(int i) {
            return new SymbolsGroupRecord[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
    }

    private SymbolsGroupRecord(int i, String str, String str2) {
        this.m = i;
        this.n = str;
        this.o = str2;
    }

    private SymbolsGroupRecord(int i, MQString mQString, MQString mQString2) {
        this(i, mQString.toString(), mQString2.toString());
    }
}
