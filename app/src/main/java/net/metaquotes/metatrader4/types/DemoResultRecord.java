package net.metaquotes.metatrader4.types;

import net.metaquotes.metatrader4.tools.MQString;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class DemoResultRecord {
    public final long a;
    public final String b;
    public final String c;

    private DemoResultRecord(long j, MQString mQString, MQString mQString2) {
        this.a = j;
        this.b = mQString.toString();
        this.c = mQString2.toString();
    }
}
