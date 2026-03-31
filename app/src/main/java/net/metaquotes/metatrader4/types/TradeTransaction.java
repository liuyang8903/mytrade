package net.metaquotes.metatrader4.types;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import defpackage.c03;
import defpackage.md3;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.MQString;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class TradeTransaction implements Parcelable {
    public static final Parcelable.Creator<TradeTransaction> CREATOR = new a();
    public int m;
    public int n;
    public String o;
    public byte p;
    public int q;
    public int r;
    public int s;
    public double t;
    public double u;
    public double v;
    public int w;
    public long x;
    public double y;
    public double z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TradeTransaction createFromParcel(Parcel parcel) {
            TradeTransaction tradeTransaction = new TradeTransaction();
            tradeTransaction.m = parcel.readInt();
            tradeTransaction.n = parcel.readInt();
            tradeTransaction.o = parcel.readString();
            tradeTransaction.q = parcel.readInt();
            tradeTransaction.r = parcel.readInt();
            tradeTransaction.s = parcel.readInt();
            tradeTransaction.t = parcel.readDouble();
            tradeTransaction.u = parcel.readDouble();
            tradeTransaction.v = parcel.readDouble();
            tradeTransaction.w = parcel.readInt();
            tradeTransaction.x = parcel.readLong();
            tradeTransaction.p = parcel.readByte();
            return tradeTransaction;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TradeTransaction[] newArray(int i) {
            return new TradeTransaction[i];
        }
    }

    public TradeTransaction() {
    }

    public static String a(Context context, int i, Object obj) {
        switch (i) {
            case 64:
            case 65:
            case 66:
            case 67:
                return context.getString(R.string.order_is_open);
            case 68:
            case 69:
            case 70:
            case 73:
            case 74:
                return context.getString(R.string.order_is_closed_title);
            case 71:
                return context.getString(R.string.order_is_modified_title);
            case 72:
            default:
                return "";
        }
    }

    public static SpannableStringBuilder b(Context context, int i, Object obj) {
        Resources resources = context.getResources();
        switch (i) {
            case 64:
            case 65:
            case 66:
            case 67:
                if (!(obj instanceof TradeRecord)) {
                    break;
                } else {
                    TradeRecord tradeRecord = (TradeRecord) obj;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("#");
                    spannableStringBuilder.append((CharSequence) Integer.toString(tradeRecord.c)).append((CharSequence) "\n");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) tradeRecord.b());
                    if (resources != null) {
                        int i2 = tradeRecord.e;
                        if (i2 == 0 || i2 == 2 || i2 == 4) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(resources.getColor(R.color.buy_text)), length, spannableStringBuilder.length(), 33);
                        } else {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(resources.getColor(R.color.sell_text)), length, spannableStringBuilder.length(), 33);
                        }
                    }
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) c03.r(md3.a(tradeRecord.f), true));
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) tradeRecord.a).append((CharSequence) " at ");
                    spannableStringBuilder.append((CharSequence) c03.n(tradeRecord.m, tradeRecord.b, 0));
                    spannableStringBuilder.append((CharSequence) "\nsl: ");
                    spannableStringBuilder.append((CharSequence) c03.n(tradeRecord.g, tradeRecord.b, 0));
                    spannableStringBuilder.append((CharSequence) " tp: ");
                    spannableStringBuilder.append((CharSequence) c03.n(tradeRecord.h, tradeRecord.b, 0));
                    break;
                }
            case 68:
            case 69:
            case 70:
                if (!(obj instanceof TradeRecord)) {
                    break;
                } else {
                    TradeRecord tradeRecord2 = (TradeRecord) obj;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("#");
                    spannableStringBuilder2.append((CharSequence) Integer.toString(tradeRecord2.c)).append((CharSequence) "\n");
                    int length2 = spannableStringBuilder2.length();
                    if (resources != null) {
                        int i3 = tradeRecord2.e;
                        if (i3 == 0 || i3 == 2 || i3 == 4) {
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(resources.getColor(R.color.buy_text)), length2, spannableStringBuilder2.length(), 33);
                        } else {
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(resources.getColor(R.color.sell_text)), length2, spannableStringBuilder2.length(), 33);
                        }
                    }
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) c03.r(md3.a(tradeRecord2.f), true));
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) tradeRecord2.a).append((CharSequence) "\nsl: ");
                    spannableStringBuilder2.append((CharSequence) c03.n(tradeRecord2.g, tradeRecord2.b, 0));
                    spannableStringBuilder2.append((CharSequence) " tp: ");
                    spannableStringBuilder2.append((CharSequence) c03.n(tradeRecord2.h, tradeRecord2.b, 0));
                    spannableStringBuilder2.append((CharSequence) "\n").append((CharSequence) context.getString(R.string.order_is_closed, c03.n(tradeRecord2.n, tradeRecord2.b, 0)));
                    break;
                }
            case 71:
                if (!(obj instanceof TradeRecord)) {
                    break;
                } else {
                    TradeRecord tradeRecord3 = (TradeRecord) obj;
                    break;
                }
            case 73:
                if (!(obj instanceof int[])) {
                    break;
                } else {
                    int[] iArr = (int[]) obj;
                    if (iArr.length == 2) {
                        break;
                    } else {
                        break;
                    }
                }
            case 74:
                if (!(obj instanceof MQString)) {
                    break;
                } else {
                    MQString mQString = (MQString) obj;
                    StringBuilder sb = new StringBuilder(context.getString(R.string.position_multiple_close_by));
                    sb.append(" '");
                    sb.append(mQString.toString());
                    sb.append("'");
                    mQString.e();
                    break;
                }
        }
        return new SpannableStringBuilder("");
    }

    public static int c(int i) {
        if (i == 3) {
            return R.string.request_invalid;
        }
        if (i == 6) {
            return R.string.request_no_connection;
        }
        if (i == 139) {
            return R.string.request_order_locked;
        }
        if (i != 141) {
            switch (i) {
                case ChatMessage.IS_IMAGE /* 128 */:
                    break;
                case 129:
                    break;
                case 130:
                    break;
                case 131:
                    break;
                case 132:
                    break;
                case 133:
                    break;
                case 134:
                    break;
                case 135:
                    break;
                case 136:
                    break;
                case 137:
                    break;
                default:
                    switch (i) {
                    }
            }
            return R.string.request_too_many;
        }
        return R.string.request_too_many;
    }

    private boolean getParams(int[] iArr, double[] dArr, MQString mQString) {
        if (iArr == null || iArr.length != 7 || dArr == null || dArr.length != 3 || mQString == null) {
            return false;
        }
        iArr[0] = this.m;
        iArr[1] = this.q;
        iArr[2] = this.r;
        iArr[3] = this.s;
        iArr[4] = this.w;
        iArr[5] = this.n;
        iArr[6] = (int) (this.x / 1000);
        dArr[0] = this.t;
        dArr[1] = this.u;
        dArr[2] = this.v;
        mQString.a(this.o);
        return true;
    }

    public SpannableStringBuilder d(Context context, TradeRecord tradeRecord) {
        switch (this.r) {
            case 64:
            case 65:
            case 66:
            case 67:
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TradeRecord.c(this.s));
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) c03.r(md3.a(this.q), true));
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.o).append((CharSequence) " at ").append((CharSequence) c03.n(this.v, this.p, 0));
                spannableStringBuilder.append((CharSequence) "\nsl: ").append((CharSequence) c03.n(this.t, this.p, 0));
                spannableStringBuilder.append((CharSequence) " tp: ").append((CharSequence) c03.n(this.u, this.p, 0));
                return spannableStringBuilder;
            case 68:
            case 69:
            case 70:
            case 73:
                if (tradeRecord == null) {
                    return null;
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("#");
                spannableStringBuilder2.append((CharSequence) String.valueOf(this.m)).append((CharSequence) "\n").append((CharSequence) TradeRecord.c(tradeRecord.e)).append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) c03.r(md3.a(this.q), true));
                spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) this.o).append((CharSequence) " at ").append((CharSequence) c03.n(this.v, this.p, 0));
                spannableStringBuilder2.append((CharSequence) "\nsl: ").append((CharSequence) c03.n(tradeRecord.g, this.p, 0));
                spannableStringBuilder2.append((CharSequence) " tp: ").append((CharSequence) c03.n(tradeRecord.h, this.p, 0));
                return spannableStringBuilder2;
            case 71:
                if (tradeRecord == null) {
                    return null;
                }
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("#");
                spannableStringBuilder3.append((CharSequence) String.valueOf(this.m)).append((CharSequence) "\n").append((CharSequence) TradeRecord.c(tradeRecord.e)).append((CharSequence) " ");
                spannableStringBuilder3.append((CharSequence) c03.r(md3.a(tradeRecord.f), true));
                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) this.o);
                if (tradeRecord.e <= 1) {
                    spannableStringBuilder3.append((CharSequence) " at ").append((CharSequence) c03.n(tradeRecord.m, this.p, 0));
                } else {
                    spannableStringBuilder3.append((CharSequence) "\nprice: ").append((CharSequence) c03.n(tradeRecord.m, this.p, 0));
                    spannableStringBuilder3.append((CharSequence) " -> ");
                    spannableStringBuilder3.setSpan(new ImageSpan(context, R.drawable.ic_text_arrow, 1), spannableStringBuilder3.length() - 3, spannableStringBuilder3.length() - 1, 33);
                    spannableStringBuilder3.append((CharSequence) c03.n(this.v, this.p, 0));
                }
                spannableStringBuilder3.append((CharSequence) "\nsl: ").append((CharSequence) c03.n(tradeRecord.g, this.p, 0));
                spannableStringBuilder3.append((CharSequence) " -> ");
                spannableStringBuilder3.setSpan(new ImageSpan(context, R.drawable.ic_text_arrow, 1), spannableStringBuilder3.length() - 3, spannableStringBuilder3.length() - 1, 33);
                spannableStringBuilder3.append((CharSequence) c03.n(this.t, this.p, 0));
                spannableStringBuilder3.append((CharSequence) "\ntp: ").append((CharSequence) c03.n(tradeRecord.h, this.p, 0));
                spannableStringBuilder3.append((CharSequence) " -> ");
                spannableStringBuilder3.setSpan(new ImageSpan(context, R.drawable.ic_text_arrow, 1), spannableStringBuilder3.length() - 3, spannableStringBuilder3.length() - 1, 33);
                spannableStringBuilder3.append((CharSequence) c03.n(this.u, this.p, 0));
                return spannableStringBuilder3;
            case 72:
            default:
                return null;
            case 74:
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(context.getText(R.string.position_multiple_close_by));
                spannableStringBuilder4.append((CharSequence) " '").append((CharSequence) this.o).append((CharSequence) "'");
                return spannableStringBuilder4;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        String str = this.o;
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(", ");
        sb.append(TradeRecord.c(this.s));
        sb.append(" ");
        c03.u(sb, this.q, true);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.m);
        parcel.writeInt(this.n);
        parcel.writeString(this.o);
        parcel.writeInt(this.q);
        parcel.writeInt(this.r);
        parcel.writeInt(this.s);
        parcel.writeDouble(this.t);
        parcel.writeDouble(this.u);
        parcel.writeDouble(this.v);
        parcel.writeInt(this.w);
        parcel.writeLong(this.x);
        parcel.writeByte(this.p);
    }

    private TradeTransaction(int i, int i2, MQString mQString, int i3, int i4, int i5, double d, double d2, double d3, int i6, double d4, double d5, byte b) {
        this.m = i;
        this.n = i2;
        this.o = mQString.toString();
        this.q = i3;
        this.r = i4;
        this.s = i5;
        this.t = d;
        this.u = d2;
        this.v = d3;
        this.w = i6;
        this.y = d4;
        this.z = d5;
        this.p = b;
    }
}
