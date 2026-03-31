package net.metaquotes.metatrader4.types;

import android.text.TextUtils;
import net.metaquotes.metatrader4.tools.MQString;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MailMessage {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;
    public final long f;
    public final long g;
    public final boolean h;

    public MailMessage(long j, Object obj, Object obj2, long j2, Object obj3, long j3, long j4, boolean z) {
        this.a = j;
        this.b = obj == null ? "" : obj.toString();
        this.c = obj2 == null ? "" : obj2.toString();
        this.d = j2;
        this.e = obj3 != null ? obj3.toString() : "";
        this.f = j3;
        this.g = j4;
        this.h = z;
        if (obj instanceof MQString) {
            ((MQString) obj).e();
        }
        if (obj2 instanceof MQString) {
            ((MQString) obj2).e();
        }
        if (obj3 instanceof MQString) {
            ((MQString) obj3).e();
        }
    }

    public boolean a() {
        return this.d == 0 && TextUtils.equals("Trading Platform", this.c);
    }

    public MailMessage() {
        this.a = 0L;
        this.b = "";
        this.c = "";
        this.d = 0L;
        this.e = "";
        this.f = 0L;
        this.g = 0L;
        this.h = false;
    }
}
