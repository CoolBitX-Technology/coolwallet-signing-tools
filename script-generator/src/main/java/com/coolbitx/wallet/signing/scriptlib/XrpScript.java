/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.coolbitx.wallet.signing.scriptlib;

import com.coolbitx.wallet.signing.utils.HexUtil;
import com.coolbitx.wallet.signing.utils.ScriptArgumentComposer;
import com.coolbitx.wallet.signing.utils.ScriptAssembler;
import com.coolbitx.wallet.signing.utils.ScriptAssembler.HashType;
import com.coolbitx.wallet.signing.utils.ScriptAssembler.SignType;
import com.coolbitx.wallet.signing.utils.ScriptData;
import com.coolbitx.wallet.signing.utils.ScriptData.Buffer;
import com.coolbitx.wallet.signing.utils.ScriptRlpArray;
import com.coolbitx.wallet.signing.utils.ScriptRlpData;
import com.google.common.base.Strings;

public class XrpScript {

    public static void main(String[] args) {
        listAll();
    }

    public static void listAll() {
        System.out.println("XRP script: \n" + getXRPScript() + "\n");
        System.out.println("XRP new script: \n" + getXRPNewScript() + "\n");
        System.out.println("XRP sign message script: \n" + getXRPMessageScript() + "\n");
        System.out.println("XRP IOU RLUSD trust set script: \n" + getXRPRLUSDTrustSetScript() + "\n");
        System.out.println("XRP IOU trust set new script: \n" + getXRPTrustSetNewScript() + "\n");
        System.out.println("XRP IOU RLUSD tx script: \n" + getXRPIOURLUSDScript() + "\n");
        System.out.println("XRP IOU new tx script: \n" + getXRPIOUNewScript() + "\n");
        System.out.println("XRP account set script: \n" + getXRPAccountSetScript() + "\n");
    }

    public static String getXRPScript() {
        ScriptArgumentComposer sac = new ScriptArgumentComposer();
        ScriptData argAccount = sac.getArgument(20);
        ScriptData argPublicKey = sac.getArgument(33);
        ScriptData argDest = sac.getArgument(20);
        ScriptData argPadding1 = sac.getArgument(1);
        ScriptData argAmount = sac.getArgument(7);
        ScriptData argPadding2 = sac.getArgument(1);
        ScriptData argFee = sac.getArgument(7);
        ScriptData argSequence = sac.getArgument(4);
        ScriptData argLastLedgerSequence = sac.getArgument(4);
        ScriptData argTag = sac.getArgument(4);
        ScriptData argFlags = sac.getArgument(4);

        String script = new ScriptAssembler().setCoinType(0x90)
            .copyString("5354580012000022")
            .copyArgument(argFlags)
            .copyString("24")
            .copyArgument(argSequence)
            .copyString("2E")
            .copyArgument(argTag)
            .copyString("201B")
            .copyArgument(argLastLedgerSequence)
            .copyString("6140")
            .copyArgument(argAmount)
            .copyString("6840")
            .copyArgument(argFee)
            .copyString("7321")
            .copyArgument(argPublicKey)
            .copyString("8114")
            .copyArgument(argAccount)
            .copyString("8314")
            .copyArgument(argDest)
            .showMessage("XRP")
            .copyString("00", Buffer.CACHE2)
            .copyArgument(argDest, Buffer.CACHE2)
            .hash(ScriptData.getDataBufferAll(Buffer.CACHE2), Buffer.CACHE2, HashType.DoubleSHA256)
            .copyString(HexUtil.toHexString("rpshnaf39wBUDNEGHJKLM4PQRST7VWXYZ2bcdeCg65jkm8oFqi1tuvAxyz"),
                Buffer.CACHE1)
            .baseConvert(ScriptData.getBuffer(Buffer.CACHE2, 0, 25), Buffer.CACHE2, 45, ScriptAssembler.cache1Charset,
                ScriptAssembler.zeroInherit)
            .showAddress(ScriptData.getDataBufferAll(Buffer.CACHE2, 53))
            .showAmount(argAmount, 6)
            .showPressButton()
            .setHeader(HashType.SHA512, SignType.ECDSA)
            .getScript();
        return script;
    }

    public static String XRPScriptSignature = Strings.padStart(
        "304402206B2A707864EB98033BF83A80E8FDD7FCF903CC059ABC0E4FBB317040B6E9AD1D02203DCD2BDC4480B88DB0D9DC74948BAF6BD62203E90AE39990978999ABEAEABA63",
        144, '0');

    public static String getXRPNewScript() {
        ScriptRlpArray array = new ScriptRlpArray();
        ScriptRlpData argFlags = array.getRlpItemArgument(); // 4 bytes or null
        ScriptRlpData argSequence = array.getRlpItemArgument(); // 4 bytes
        ScriptRlpData argDestinationTag = array.getRlpItemArgument(); // 4 bytes or null
        ScriptRlpData argLastLedgerSequence = array.getRlpItemArgument(); // 4 bytes
        ScriptRlpData argAmount = array.getRlpItemArgument(); // 7 bytes
        ScriptRlpData argFee = array.getRlpItemArgument(); // 7 bytes
        ScriptRlpData argPublicKey = array.getRlpItemArgument(); // 33 bytes
        ScriptRlpData argAccount = array.getRlpItemArgument(); // 20 bytes
        ScriptRlpData argDest = array.getRlpItemArgument(); // 20 bytes
        ScriptRlpArray argMemos = array.getRlpArrayArgument(); // variable array of bytes or null
        ScriptRlpData argMemoType = argMemos.getRlpItemArgument(); // variable byte or null
        ScriptRlpData argMemoData = argMemos.getRlpItemArgument(); // variable bytes or null
        ScriptRlpData argMemoFormat = argMemos.getRlpItemArgument(); // variable byte or null

        String script = new ScriptAssembler().setCoinType(0x90)
            .copyString("53545800")
            .copyString("12") // TransactionType
            .copyString("0000")
            .isEmpty(argFlags, "", new ScriptAssembler().copyString("22").copyArgument(argFlags).getScript()) // Flags
            .copyString("24") // Sequence
            .copyArgument(argSequence)
            .isEmpty(argDestinationTag, "",
                new ScriptAssembler().copyString("2E").copyArgument(argDestinationTag).getScript()) // DestinationTag
            .copyString("201B") // LastLedgerSequence, although optional, is strongly recommended
            .copyArgument(argLastLedgerSequence)
            .copyString("6140") // Amount
            .copyArgument(argAmount)
            .copyString("6840") // Fee
            .copyArgument(argFee)
            .copyString("7321") // SigningPubKey
            .copyArgument(argPublicKey)
            .copyString("8114") // Account
            .copyArgument(argAccount)
            .copyString("8314") // Destination
            .copyArgument(argDest)
            .isEmpty(argMemos, "", new ScriptAssembler().copyString("F9")
                .copyString("EA")
                .isEmpty(argMemoType, "", new ScriptAssembler().copyString("7C").copyArgument(argMemoType).getScript())
                .isEmpty(argMemoData, "", new ScriptAssembler().copyString("7D").copyArgument(argMemoData).getScript())
                .isEmpty(argMemoFormat, "",
                    new ScriptAssembler().copyString("7E").copyArgument(argMemoFormat).getScript())
                .copyString("E1")
                .copyString("F1")
                .getScript())
            .showMessage("XRP")
            .copyString("00", Buffer.CACHE2)
            .copyArgument(argDest, Buffer.CACHE2)
            .hash(ScriptData.getDataBufferAll(Buffer.CACHE2), Buffer.CACHE2, HashType.DoubleSHA256)
            .copyString(HexUtil.toHexString("rpshnaf39wBUDNEGHJKLM4PQRST7VWXYZ2bcdeCg65jkm8oFqi1tuvAxyz"),
                Buffer.CACHE1)
            .baseConvert(ScriptData.getBuffer(Buffer.CACHE2, 0, 25), Buffer.CACHE2, 45, ScriptAssembler.cache1Charset,
                ScriptAssembler.zeroInherit)
            .showAddress(ScriptData.getDataBufferAll(Buffer.CACHE2, 53))
            .showAmount(argAmount, 6)
            .showPressButton()
            .setHeader(HashType.SHA512, SignType.ECDSA)
            .getScript();
        return script;
    }

    public static String XRPNewScriptSignature = Strings.padStart(
        "3044022011a087b28a0011597df3e6b495d7601a972022ad7233fe3e1e98d10b00d0b3f9022020e3b9b6c2f2b44decc1b33388dc44b5dedf095a73e43914c4a1959f5a055ecb",
        144, '0');

    public static String getXRPMessageScript() {
        ScriptArgumentComposer sac = new ScriptArgumentComposer();
        ScriptData argMessage = sac.getArgumentAll();

        String script = new ScriptAssembler().setCoinType(0x90)
            .copyString("16585250205369676E6564204D6573736167653A0A") // \x16XRP Signed Message:\n
            .copyArgument(argMessage)
            .showMessage("XRP")
            .showWrap("MESSAGE", "")
            .showPressButton()
            .setHeader(HashType.SHA512, SignType.ECDSA)
            .getScript();
        return script;
    }

    public static String XRPMessageScriptSignature = Strings.padStart(
        "3045022100c506a4230844357bfb3ca1fe11c811302da05a7dc56de044dd149ce4f5471aa90220670efa881aaf65da22517348ca4ce4f1f5cbf3b793da377a050293b6ec13d1d4",
        144, '0');

    public static String getXRPRLUSDTrustSetScript() {
        ScriptRlpArray array = new ScriptRlpArray();
        ScriptRlpData argFlags = array.getRlpItemArgument(); // 4 bytes or null
        ScriptRlpData argSequence = array.getRlpItemArgument(); // 4 bytes
        ScriptRlpData argDestinationTag = array.getRlpItemArgument(); // 4 bytes or null
        ScriptRlpData argLastLedgerSequence = array.getRlpItemArgument(); // 4 bytes
        ScriptRlpData argLimitAmount = array.getRlpItemArgument(); // 8 bytes
        ScriptRlpData argFee = array.getRlpItemArgument(); // 7 bytes
        ScriptRlpData argPublicKey = array.getRlpItemArgument(); // 33 bytes
        ScriptRlpData argAccount = array.getRlpItemArgument(); // 20 bytes

        String script = new ScriptAssembler().setCoinType(0x90)
            .copyString("53545800")
            .copyString("12") // TransactionType
            .copyString("0014")
            .isEmpty(argFlags, "", new ScriptAssembler().copyString("22").copyArgument(argFlags).getScript()) // Flags
            .copyString("24") // Sequence
            .copyArgument(argSequence)
            .isEmpty(argDestinationTag, "", // DestinationTag
                new ScriptAssembler().copyString("2E").copyArgument(argDestinationTag).getScript())
            .copyString("201B") // LastLedgerSequence, although optional, is strongly recommended
            .copyArgument(argLastLedgerSequence)
            .copyString("63")
            .copyArgument(argLimitAmount)
            .copyString("524C555344000000000000000000000000000000")
            .copyString("E5E961C6A025C9404AA7B662DD1DF975BE75D13E")
            .copyString("6840") // Fee
            .copyArgument(argFee)
            .copyString("7321") // SigningPubKey
            .copyArgument(argPublicKey)
            .copyString("8114") // Account
            .copyArgument(argAccount)
            .showMessage("XRP")
            .showMessage("TRUST")
            .showMessage("RLUSD")
            .copyString("724D78434B62454477717237365175686553554D64454766344239784A386D354465", Buffer.CACHE1)
            .showAddress(ScriptData.getDataBufferAll(Buffer.CACHE1))
            .showPressButton()
            .setHeader(HashType.SHA512, SignType.ECDSA)
            .getScript();
        return script;
    }

    public static String XRPRLUSDTrustSetScriptSignature = Strings.padStart(
        "304502200751b793863ee64da47c7352cabda8a7be3ae63d10e75cb543d16c40bce60480022100d631f5d53d233516b86dae5c4a523973894ca28655af391e1b3d03f0279b31df",
        144, '0');

    public static String getXRPTrustSetNewScript() {
        ScriptRlpArray array = new ScriptRlpArray();
        ScriptRlpData argFlags = array.getRlpItemArgument(); // 4 bytes or null
        ScriptRlpData argSequence = array.getRlpItemArgument(); // 4 bytes
        ScriptRlpData argDestinationTag = array.getRlpItemArgument(); // 4 bytes or null
        ScriptRlpData argLastLedgerSequence = array.getRlpItemArgument(); // 4 bytes
        ScriptRlpData argLimitAmount = array.getRlpItemArgument(); // 8 bytes
        ScriptRlpData argFee = array.getRlpItemArgument(); // 7 bytes
        ScriptRlpData argPublicKey = array.getRlpItemArgument(); // 33 bytes
        ScriptRlpData argAccount = array.getRlpItemArgument(); // 20 bytes
        // IOU Info
        ScriptRlpArray argTokenInfoEntry = array.getRlpArrayArgument();
        ScriptRlpData argTokenInfo = argTokenInfoEntry.getRlpItemArgument(); // 48 bytes[nameLength(1B)][name(padding zero)(7B)][tokenCode(20B)][issuerAccount(20B)]
        ScriptRlpData argTokenInfoSign = argTokenInfoEntry.getRlpItemArgument(); // signature, front-padded with zero to 72 bytes

        String script = new ScriptAssembler().setCoinType(0x90)
            .copyString("53545800")
            .copyString("12") // TransactionType
            .copyString("0014")
            .isEmpty(argFlags, "", new ScriptAssembler().copyString("22").copyArgument(argFlags).getScript()) // Flags
            .copyString("24") // Sequence
            .copyArgument(argSequence)
            .isEmpty(argDestinationTag, "", // DestinationTag
                new ScriptAssembler().copyString("2E").copyArgument(argDestinationTag).getScript())
            .copyString("201B") // LastLedgerSequence, although optional, is strongly recommended
            .copyArgument(argLastLedgerSequence)
            .copyArgument(argTokenInfo, Buffer.CACHE1)
            .copyString("63")
            .copyArgument(argLimitAmount)
            .copyArgument(ScriptData.getBuffer(Buffer.CACHE1, 8, 40))
            .copyString("6840") // Fee
            .copyArgument(argFee)
            .copyString("7321") // SigningPubKey
            .copyArgument(argPublicKey)
            .copyString("8114") // Account
            .copyArgument(argAccount)
            .showMessage("XRP")
            .showMessage("TRUST")
            .ifSigned(argTokenInfoEntry, "",
                new ScriptAssembler().copyString(HexUtil.toHexString("@"), Buffer.CACHE1).getScript())
            .setBufferInt(ScriptData.getBuffer(Buffer.CACHE1, 0, 1), 1, 7)
            .copyArgument(ScriptData.getBuffer(Buffer.CACHE1, 1, ScriptData.bufInt), Buffer.CACHE1)
            .showMessage(ScriptData.getDataBufferAll(Buffer.CACHE1, 48))
            .copyString("00", Buffer.CACHE2)
            .copyArgument(ScriptData.getBuffer(Buffer.CACHE1, 28, 20), Buffer.CACHE2)
            .hash(ScriptData.getDataBufferAll(Buffer.CACHE2), Buffer.CACHE2, HashType.DoubleSHA256)
            .clearBuffer(Buffer.CACHE1)
            .copyString(HexUtil.toHexString("rpshnaf39wBUDNEGHJKLM4PQRST7VWXYZ2bcdeCg65jkm8oFqi1tuvAxyz"),
                Buffer.CACHE1)

            .baseConvert(ScriptData.getBuffer(Buffer.CACHE2, 0, 25), Buffer.CACHE2, 45, ScriptAssembler.cache1Charset,
                ScriptAssembler.zeroInherit)
            .showAddress(ScriptData.getDataBufferAll(Buffer.CACHE2, 53))
            .showPressButton()
            .setHeader(HashType.SHA512, SignType.ECDSA)
            .getScript();
        return script;
    }

    public static String XRPTrustSetNewScriptSignature = Strings.padStart(
        "3045022100947549f82cc152b67d084bbd05d93f3a16130abf9d06d8ce5529df31ca844b4d02200db10fcb774db8fce786855ee689c995c5f0653ba00aacedb4a98a05c9bad7d3",
        144, '0');

    public static String getXRPIOURLUSDScript() {
        ScriptRlpArray array = new ScriptRlpArray();
        ScriptRlpData argFlags = array.getRlpItemArgument(); // 4 bytes or null
        ScriptRlpData argSequence = array.getRlpItemArgument(); // 4 bytes
        ScriptRlpData argDestinationTag = array.getRlpItemArgument(); // 4 bytes or null
        ScriptRlpData argLastLedgerSequence = array.getRlpItemArgument(); // 4 bytes
        ScriptRlpData argAmount = array.getRlpItemArgument(); // 54 bits data put in 54 bytes array
        ScriptRlpData argDeciaml = array.getRlpItemArgument(); // 1 byte
        ScriptRlpData argFee = array.getRlpItemArgument(); // 7 bytes
        ScriptRlpData argPublicKey = array.getRlpItemArgument(); // 33 bytes
        ScriptRlpData argAccount = array.getRlpItemArgument(); // 20 bytes
        ScriptRlpData argDest = array.getRlpItemArgument(); // 20 bytes
        ScriptRlpArray argMemos = array.getRlpArrayArgument(); // variable array of bytes or null
        ScriptRlpData argMemoType = argMemos.getRlpItemArgument(); // variable byte or null
        ScriptRlpData argMemoData = argMemos.getRlpItemArgument(); // variable bytes or null
        ScriptRlpData argMemoFormat = argMemos.getRlpItemArgument(); // variable byte or null

        String script = new ScriptAssembler().setCoinType(0x90)
            .copyString("53545800")
            .copyString("12") // TransactionType
            .copyString("0000")
            .isEmpty(argFlags, "", new ScriptAssembler().copyString("22").copyArgument(argFlags).getScript()) // Flags
            .copyString("24") // Sequence
            .copyArgument(argSequence)
            .isEmpty(argDestinationTag, "", // DestinationTag
                new ScriptAssembler().copyString("2E").copyArgument(argDestinationTag).getScript())
            .copyString("201B") // LastLedgerSequence, although optional, is strongly recommended
            .copyArgument(argLastLedgerSequence)
            .copyString("61") // Amount
            .ifEqual(argDeciaml, "00", new ScriptAssembler().copyString("8000000000000000", Buffer.CACHE1).getScript(),
                new ScriptAssembler().copyString("0101", Buffer.CACHE2)
                    .ifRange(argDeciaml, "08", "16", new ScriptAssembler().switchString(argDeciaml, Buffer.CACHE2,
                        "[],[],[],[],[],[],[],[],0001000101000001,0001000101000000,0001000100010101,0001000100010100,0001000100010001,0001000100010000,0001000100000101,0001000100000100,0001000100000001,0001000100000000,0001000001010101,0001000001010100,0001000001010001,0001000001010000,0001000001000101")
                        .getScript(), ScriptAssembler.throwSEError)
                    .copyArgument(argAmount, Buffer.CACHE2)
                    .bitToByte(ScriptData.getDataBufferAll(Buffer.CACHE2), Buffer.CACHE1)
                    .clearBuffer(Buffer.CACHE2)
                    .getScript())
            .copyString("524C555344000000000000000000000000000000", Buffer.CACHE1)
            .copyString("E5E961C6A025C9404AA7B662DD1DF975BE75D13E", Buffer.CACHE1)
            .copyArgument(ScriptData.getDataBufferAll(Buffer.CACHE1))
            .copyString("6840") // Fee
            .copyArgument(argFee)
            .copyString("7321") // SigningPubKey
            .copyArgument(argPublicKey)
            .copyString("8114") // Account
            .copyArgument(argAccount)
            .copyString("8314") // Destination
            .copyArgument(argDest)
            .isEmpty(argMemos, "", new ScriptAssembler().copyString("F9")
                .copyString("EA")
                .isEmpty(argMemoType, "", new ScriptAssembler().copyString("7C").copyArgument(argMemoType).getScript())
                .isEmpty(argMemoData, "", new ScriptAssembler().copyString("7D").copyArgument(argMemoData).getScript())
                .isEmpty(argMemoFormat, "",
                    new ScriptAssembler().copyString("7E").copyArgument(argMemoFormat).getScript())
                .copyString("E1")
                .copyString("F1")
                .getScript())
            .showMessage("XRP")
            .showMessage("RLUSD")
            .copyString("00", Buffer.CACHE2)
            .copyArgument(argDest, Buffer.CACHE2)
            .hash(ScriptData.getDataBufferAll(Buffer.CACHE2), Buffer.CACHE2, HashType.DoubleSHA256)
            .clearBuffer(Buffer.CACHE1)
            .copyString(HexUtil.toHexString("rpshnaf39wBUDNEGHJKLM4PQRST7VWXYZ2bcdeCg65jkm8oFqi1tuvAxyz"),
                Buffer.CACHE1)
            .baseConvert(ScriptData.getBuffer(Buffer.CACHE2, 0, 25), Buffer.CACHE2, 45, ScriptAssembler.cache1Charset,
                ScriptAssembler.zeroInherit)
            .showAddress(ScriptData.getDataBufferAll(Buffer.CACHE2, 53))
            .clearBuffer(Buffer.CACHE1)
            .clearBuffer(Buffer.CACHE2)
            .ifEqual(argDeciaml, "00",
                new ScriptAssembler().copyString("00", Buffer.CACHE1)
                    .showAmount(ScriptData.getDataBufferAll(Buffer.CACHE1), 0)
                    .getScript(),
                new ScriptAssembler().copyString("0000", Buffer.CACHE1)
                    .copyArgument(argAmount, Buffer.CACHE1)
                    .bitToByte(ScriptData.getDataBufferAll(Buffer.CACHE1), Buffer.CACHE2)
                    .setBufferInt(argDeciaml, 8, 22)
                    .showAmount(ScriptData.getDataBufferAll(Buffer.CACHE2), ScriptData.bufInt)
                    .getScript())
            .showPressButton()
            .setHeader(HashType.SHA512, SignType.ECDSA)
            .getScript();
        return script;
    }

    public static String XRPIOURLUSDScriptSignature = Strings.padStart(
        "304502203bb5a2c869d19ad8d1e9ba0401e0e7fc300f29a1271816dd5eb668e0e8686556022100a21a66938342f4795d4f207758a77e0ffa24efa158c66064dce5f6fc8e8c9b50",
        144, '0');

    public static String getXRPIOUNewScript() {
        ScriptRlpArray array = new ScriptRlpArray();
        ScriptRlpData argFlags = array.getRlpItemArgument(); // 4 bytes or null
        ScriptRlpData argSequence = array.getRlpItemArgument(); // 4 bytes
        ScriptRlpData argDestinationTag = array.getRlpItemArgument(); // 4 bytes or null
        ScriptRlpData argLastLedgerSequence = array.getRlpItemArgument(); // 4 bytes
        ScriptRlpData argAmount = array.getRlpItemArgument(); // 54 bits data put in 54 bytes array
        ScriptRlpData argDeciaml = array.getRlpItemArgument(); // 1 byte
        ScriptRlpData argFee = array.getRlpItemArgument(); // 7 bytes
        ScriptRlpData argPublicKey = array.getRlpItemArgument(); // 33 bytes
        ScriptRlpData argAccount = array.getRlpItemArgument(); // 20 bytes
        ScriptRlpData argDest = array.getRlpItemArgument(); // 20 bytes
        ScriptRlpArray argMemos = array.getRlpArrayArgument(); // variable array of bytes or null
        ScriptRlpData argMemoType = argMemos.getRlpItemArgument(); // variable byte or null
        ScriptRlpData argMemoData = argMemos.getRlpItemArgument(); // variable bytes or null
        ScriptRlpData argMemoFormat = argMemos.getRlpItemArgument(); // variable byte or null
        // IOU Info
        ScriptRlpArray argTokenInfoEntry = array.getRlpArrayArgument();
        ScriptRlpData argTokenInfo = argTokenInfoEntry.getRlpItemArgument(); // 48 bytes[nameLength(1B)][name(padding zero)(7B)][tokenCode(20B)][issuerAccount(20B)]
        ScriptRlpData argTokenInfoSign = argTokenInfoEntry.getRlpItemArgument(); // signature, front-padded with zero to 72 bytes

        String script = new ScriptAssembler().setCoinType(0x90)
            .copyString("53545800")
            .copyString("12") // TransactionType
            .copyString("0000")
            .isEmpty(argFlags, "", new ScriptAssembler().copyString("22").copyArgument(argFlags).getScript()) // Flags
            .copyString("24") // Sequence
            .copyArgument(argSequence)
            .isEmpty(argDestinationTag, "", // DestinationTag
                new ScriptAssembler().copyString("2E").copyArgument(argDestinationTag).getScript())
            .copyString("201B") // LastLedgerSequence, although optional, is strongly recommended
            .copyArgument(argLastLedgerSequence)
            .copyString("61") // Amount
            .ifEqual(argDeciaml, "00", new ScriptAssembler().copyString("8000000000000000", Buffer.CACHE1).getScript(),
                new ScriptAssembler().copyString("0101", Buffer.CACHE2)
                    .ifRange(argDeciaml, "08", "16", new ScriptAssembler().switchString(argDeciaml, Buffer.CACHE2,
                        "[],[],[],[],[],[],[],[],0001000101000001,0001000101000000,0001000100010101,0001000100010100,0001000100010001,0001000100010000,0001000100000101,0001000100000100,0001000100000001,0001000100000000,0001000001010101,0001000001010100,0001000001010001,0001000001010000,0001000001000101")
                        .getScript(), ScriptAssembler.throwSEError)
                    .copyArgument(argAmount, Buffer.CACHE2)
                    .bitToByte(ScriptData.getDataBufferAll(Buffer.CACHE2), Buffer.CACHE1)
                    .clearBuffer(Buffer.CACHE2)
                    .getScript())
            .copyArgument(argTokenInfo, Buffer.CACHE2)
            .copyArgument(ScriptData.getBuffer(Buffer.CACHE2, 8, 40), Buffer.CACHE1)
            .copyArgument(ScriptData.getDataBufferAll(Buffer.CACHE1))
            .copyString("6840") // Fee
            .copyArgument(argFee)
            .copyString("7321") // SigningPubKey
            .copyArgument(argPublicKey)
            .copyString("8114") // Account
            .copyArgument(argAccount)
            .copyString("8314") // Destination
            .copyArgument(argDest)
            .isEmpty(argMemos, "", new ScriptAssembler().copyString("F9")
                .copyString("EA")
                .isEmpty(argMemoType, "", new ScriptAssembler().copyString("7C").copyArgument(argMemoType).getScript())
                .isEmpty(argMemoData, "", new ScriptAssembler().copyString("7D").copyArgument(argMemoData).getScript())
                .isEmpty(argMemoFormat, "",
                    new ScriptAssembler().copyString("7E").copyArgument(argMemoFormat).getScript())
                .copyString("E1")
                .copyString("F1")
                .getScript())
            .showMessage("XRP")
            .ifSigned(argTokenInfoEntry, "",
                new ScriptAssembler().copyString(HexUtil.toHexString("@"), Buffer.CACHE2).getScript())
            .setBufferInt(ScriptData.getBuffer(Buffer.CACHE2, 0, 1), 1, 7)
            .copyArgument(ScriptData.getBuffer(Buffer.CACHE2, 1, ScriptData.bufInt), Buffer.CACHE2)
            .showMessage(ScriptData.getDataBufferAll(Buffer.CACHE2, 48))
            .clearBuffer(Buffer.CACHE2)
            .copyString("00", Buffer.CACHE2)
            .copyArgument(argDest, Buffer.CACHE2)
            .hash(ScriptData.getDataBufferAll(Buffer.CACHE2), Buffer.CACHE2, HashType.DoubleSHA256)
            .clearBuffer(Buffer.CACHE1)
            .copyString(HexUtil.toHexString("rpshnaf39wBUDNEGHJKLM4PQRST7VWXYZ2bcdeCg65jkm8oFqi1tuvAxyz"),
                Buffer.CACHE1)
            .baseConvert(ScriptData.getBuffer(Buffer.CACHE2, 0, 25), Buffer.CACHE2, 45, ScriptAssembler.cache1Charset,
                ScriptAssembler.zeroInherit)
            .showAddress(ScriptData.getDataBufferAll(Buffer.CACHE2, 53))
            .clearBuffer(Buffer.CACHE1)
            .clearBuffer(Buffer.CACHE2)
            .ifEqual(argDeciaml, "00",
                new ScriptAssembler().copyString("00", Buffer.CACHE1)
                    .showAmount(ScriptData.getDataBufferAll(Buffer.CACHE1), 0)
                    .getScript(),
                new ScriptAssembler().copyString("0000", Buffer.CACHE1)
                    .copyArgument(argAmount, Buffer.CACHE1)
                    .bitToByte(ScriptData.getDataBufferAll(Buffer.CACHE1), Buffer.CACHE2)
                    .setBufferInt(argDeciaml, 8, 22)
                    .showAmount(ScriptData.getDataBufferAll(Buffer.CACHE2), ScriptData.bufInt)
                    .getScript())
            .showPressButton()
            .setHeader(HashType.SHA512, SignType.ECDSA)
            .getScript();
        return script;
    }

    public static String XRPIOUNewScriptSignature = Strings.padStart(
        "3045022009186c9a45c9eea3b1068471b082867ec9113e4c855ea059690c60a5b18abca4022100b599ff41b122c13bd7b71eccbccf063560fe2f99493e6c9a583b296845ac8c67",
        144, '0');

    // Only supports a no-op AccountSet with an optional memo, used to prove account ownership.
    // Flags and the AccountSet-specific fields (SetFlag, ClearFlag, Domain, etc.) are excluded
    // because they change account settings, which the card cannot display to the user.
    public static String getXRPAccountSetScript() {
        ScriptArgumentComposer sac = new ScriptArgumentComposer();
        ScriptData argSequence = sac.getArgument(4);
        ScriptData argLastLedgerSequence = sac.getArgument(4);
        ScriptData argFeeHighBytes = sac.getArgumentUnion(0, 5);
        ScriptData argFee = sac.getArgument(7);
        ScriptData argPublicKey = sac.getArgument(33);
        ScriptData argAccount = sac.getArgument(20);

        ScriptAssembler assembler = new ScriptAssembler().setCoinType(0x90)
            .copyString("53545800")
            .copyString("12") // TransactionType
            .copyString("0003")
            .copyString("24") // Sequence
            .copyArgument(argSequence)
            .copyString("201B") // LastLedgerSequence, although optional, is strongly recommended
            .copyArgument(argLastLedgerSequence)
            .copyString("6840") // Fee
            // The card shows this transaction as a message, but anyone holding the signed blob can broadcast it.
            // Fee is the only value it can spend, so its high 5 bytes must be zero, capping it at 65,535 drops.
            // ifEqual is used because the firmware's ifRange compares bytes as signed values.
            .ifEqual(argFeeHighBytes, "0000000000", "", ScriptAssembler.throwSEError)
            .copyArgument(argFee)
            .copyString("7321") // SigningPubKey
            .copyArgument(argPublicKey)
            .copyString("8114") // Account
            .copyArgument(argAccount);

        copyMemo(assembler, sac);

        return assembler.showMessage("XRP")
            .showWrap("MESSAGE", "")
            .showPressButton()
            .setHeader(HashType.SHA512, SignType.ECDSA)
            .getScript();
    }

    // MemoType and MemoFormat are capped at 127 bytes: the firmware reads and compares a 1-byte length as signed,
    // so 128 and above would be negative.
    private static void copyMemo(ScriptAssembler assembler, ScriptArgumentComposer sac) {
        ScriptData argMemoTypeLength = sac.getArgument(1); // 0 means no MemoType
        ScriptData argMemoType = sac.getArgumentVariableLength(127);
        ScriptData argMemoFormatLength = sac.getArgument(1); // 0 means no MemoFormat
        ScriptData argMemoFormat = sac.getArgumentVariableLength(127);
        ScriptData argMemoDataPartsNumber = sac.getArgumentUnion(0, 1); // 0 means no memo

        String memo = new ScriptAssembler()
            .copyString("F9") // Memos
            .copyString("EA") // Memo
            .ifEqual(argMemoTypeLength, "00", "", new ScriptAssembler()
                .setBufferInt(argMemoTypeLength, 1, 127)
                .copyString("7C") // MemoType
                .copyArgument(argMemoTypeLength)
                .copyArgument(argMemoType)
                .getScript())
            .copyString("7D") // MemoData
            .getScript()
            + getMemoDataScript(sac)
            + new ScriptAssembler()
                .ifEqual(argMemoFormatLength, "00", "", new ScriptAssembler()
                    .setBufferInt(argMemoFormatLength, 1, 127)
                    .copyString("7E") // MemoFormat
                    .copyArgument(argMemoFormatLength)
                    .copyArgument(argMemoFormat)
                    .getScript())
                .copyString("E1")
                .copyString("F1")
                .getScript();

        assembler.ifEqual(argMemoDataPartsNumber, "00", "", memo);
    }

    // MemoData is split into three parts. Every part before the final one is full:
    //   memoDataPartsNumber: how many parts are used
    //   memoDataFinalPartLength: how many bytes of the final part are used
    // The length prefix depends on the length, and its last byte always equals memoDataFinalPartLength:
    //   1 part:    1-192 bytes, prefix is memoDataFinalPartLength
    //   2 parts: 193-448 bytes, prefix is C1 + memoDataFinalPartLength
    //   3 parts: 449-704 bytes, prefix is C2 + memoDataFinalPartLength
    // memoDataFinalPartLength takes 2 bytes because a 1-byte length is read as signed.
    // Reading a 2-byte length needs Pro SE 336 or above: older firmware reads only its first byte.
    private static String getMemoDataScript(ScriptArgumentComposer sac) {
        ScriptData argMemoDataPartsNumber = sac.getArgument(1);
        ScriptData argMemoDataFinalPartLengthByte1 = sac.getArgumentUnion(0, 1);
        ScriptData argMemoDataFinalPartLengthByte2 = sac.getArgumentUnion(1, 1);
        ScriptData argMemoDataFinalPartLength = sac.getArgument(2);
        // Each part is read either in full, or only its first memoDataFinalPartLength bytes when it is the final part.
        ScriptData argMemoDataPart1 = sac.getArgumentUnion(0, 193);
        ScriptData argMemoDataPart1AsFinalPart = sac.getArgumentVariableLength(193);
        ScriptData argMemoDataPart2 = sac.getArgumentUnion(0, 256);
        ScriptData argMemoDataPart2AsFinalPart = sac.getArgumentVariableLength(256);
        ScriptData argMemoDataPart3AsFinalPart = sac.getArgumentVariableLength(255);

        String onePart = new ScriptAssembler()
            .ifEqual(argMemoDataFinalPartLengthByte2, "00", ScriptAssembler.throwSEError, "") // 0
            .ifRange(argMemoDataFinalPartLengthByte2, "C1", "FF", ScriptAssembler.throwSEError, "") // 193 ~ 255
            .copyArgument(argMemoDataFinalPartLengthByte2)
            .copyArgument(argMemoDataPart1AsFinalPart)
            .getScript();
        String twoParts = new ScriptAssembler()
            .copyString("C1")
            .copyArgument(argMemoDataFinalPartLengthByte2)
            .copyArgument(argMemoDataPart1)
            .copyArgument(argMemoDataPart2AsFinalPart)
            .getScript();
        String threeParts = new ScriptAssembler()
            .copyString("C2")
            .copyArgument(argMemoDataFinalPartLengthByte2)
            .copyArgument(argMemoDataPart1)
            .copyArgument(argMemoDataPart2)
            .copyArgument(argMemoDataPart3AsFinalPart)
            .getScript();

        return new ScriptAssembler()
            .ifEqual(argMemoDataFinalPartLengthByte1, "00", "", ScriptAssembler.throwSEError)
            .setBufferIntUnsafe(argMemoDataFinalPartLength)
            .ifEqual(argMemoDataPartsNumber, "01", onePart, new ScriptAssembler()
                .ifEqual(argMemoDataPartsNumber, "02", twoParts, new ScriptAssembler()
                    .ifEqual(argMemoDataPartsNumber, "03", threeParts, ScriptAssembler.throwSEError)
                    .getScript())
                .getScript())
            .getScript();
    }

    public static String XRPAccountSetScriptSignature = Strings.padStart(
        "304502206F93DD601AF2010511168BB03275D90C7C2B4DA420D72F5186FC5DB7850C22E2022100C90783D7B031D64180AA16B50454D1E97B01EE545F043077752FFBC556BFFE64",
        144, '0');

}
