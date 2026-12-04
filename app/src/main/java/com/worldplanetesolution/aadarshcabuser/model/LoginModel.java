package com.worldplanetesolution.aadarshcabuser.model;

public class LoginModel {
    int success;
    String status;
    public DataResult Data;

    public LoginModel(int success, DataResult data) {
        this.success = success;
        Data = data;
    }

    public LoginModel(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getSuccess() {
        return success;
    }

    public void setSuccess(int success) {
        this.success = success;
    }

    public DataResult getData() {
        return Data;
    }

    public void setData(DataResult data) {
        Data = data;
    }

    public class DataResult {
        String name, mobile, vehicle_name, vehicle_no, id, address, profile_image, user_id, first_name, middle_name,
                last_name, full_name, trainee_name, contact_no, car_no, image, batch_time_from, batch_time_to,
                pick_up_point, vehicle_id, batch_id, signatur_image, address_proof, age_proof;

        double Var1, Var2, Var3, Var4,
        Var5, Var6, Var7, Var8, Var9, Var10, Var11, Var12, Var13, Var14,
        Var15, Var16, Var17, Var18, Var19, Var20, Var21, Var22, Var23, Var24,
        Var25, Var26, Var27, Var28, Var29, Var30, Var31, Var32, Var33, Var34,
        Var35, Var36, Var37, Var38, Var39, Var40;
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public String getVehicle_name() {
            return vehicle_name;
        }

        public void setVehicle_name(String vehicle_name) {
            this.vehicle_name = vehicle_name;
        }

        public String getVehicle_no() {
            return vehicle_no;
        }

        public void setVehicle_no(String vehicle_no) {
            this.vehicle_no = vehicle_no;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getProfile_image() {
            return profile_image;
        }

        public void setProfile_image(String profile_image) {
            this.profile_image = profile_image;
        }

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getFirst_name() {
            return first_name;
        }

        public void setFirst_name(String first_name) {
            this.first_name = first_name;
        }

        public String getMiddle_name() {
            return middle_name;
        }

        public void setMiddle_name(String middle_name) {
            this.middle_name = middle_name;
        }

        public String getLast_name() {
            return last_name;
        }

        public void setLast_name(String last_name) {
            this.last_name = last_name;
        }

        public String getFull_name() {
            return full_name;
        }

        public void setFull_name(String full_name) {
            this.full_name = full_name;
        }

        public String getTrainee_name() {
            return trainee_name;
        }

        public void setTrainee_name(String trainee_name) {
            this.trainee_name = trainee_name;
        }

        public String getContact_no() {
            return contact_no;
        }

        public void setContact_no(String contact_no) {
            this.contact_no = contact_no;
        }

        public String getCar_no() {
            return car_no;
        }

        public void setCar_no(String car_no) {
            this.car_no = car_no;
        }

        public String getImage() {
            return image;
        }

        public void setImage(String image) {
            this.image = image;
        }

        public String getBatch_time_from() {
            return batch_time_from;
        }

        public void setBatch_time_from(String batch_time_from) {
            this.batch_time_from = batch_time_from;
        }

        public String getBatch_time_to() {
            return batch_time_to;
        }

        public void setBatch_time_to(String batch_time_to) {
            this.batch_time_to = batch_time_to;
        }

        public String getPick_up_point() {
            return pick_up_point;
        }

        public void setPick_up_point(String pick_up_point) {
            this.pick_up_point = pick_up_point;
        }

        public String getVehicle_id() {
            return vehicle_id;
        }

        public void setVehicle_id(String vehicle_id) {
            this.vehicle_id = vehicle_id;
        }

        public String getBatch_id() {
            return batch_id;
        }

        public void setBatch_id(String batch_id) {
            this.batch_id = batch_id;
        }

        public String getSignatur_image() {
            return signatur_image;
        }

        public void setSignatur_image(String signatur_image) {
            this.signatur_image = signatur_image;
        }

        public String getAddress_proof() {
            return address_proof;
        }

        public void setAddress_proof(String address_proof) {
            this.address_proof = address_proof;
        }

        public String getAge_proof() {
            return age_proof;
        }

        public void setAge_proof(String age_proof) {
            this.age_proof = age_proof;
        }

        public double getVar1() {
            return Var1;
        }

        public void setVar1(double var1) {
            Var1 = var1;
        }

        public double getVar2() {
            return Var2;
        }

        public void setVar2(double var2) {
            Var2 = var2;
        }

        public double getVar3() {
            return Var3;
        }

        public void setVar3(double var3) {
            Var3 = var3;
        }

        public double getVar4() {
            return Var4;
        }

        public void setVar4(double var4) {
            Var4 = var4;
        }

        public double getVar5() {
            return Var5;
        }

        public void setVar5(double var5) {
            Var5 = var5;
        }

        public double getVar6() {
            return Var6;
        }

        public void setVar6(double var6) {
            Var6 = var6;
        }

        public double getVar7() {
            return Var7;
        }

        public void setVar7(double var7) {
            Var7 = var7;
        }

        public double getVar8() {
            return Var8;
        }

        public void setVar8(double var8) {
            Var8 = var8;
        }

        public double getVar9() {
            return Var9;
        }

        public void setVar9(double var9) {
            Var9 = var9;
        }

        public double getVar10() {
            return Var10;
        }

        public void setVar10(double var10) {
            Var10 = var10;
        }

        public double getVar11() {
            return Var11;
        }

        public void setVar11(double var11) {
            Var11 = var11;
        }

        public double getVar12() {
            return Var12;
        }

        public void setVar12(double var12) {
            Var12 = var12;
        }

        public double getVar13() {
            return Var13;
        }

        public void setVar13(double var13) {
            Var13 = var13;
        }

        public double getVar14() {
            return Var14;
        }

        public void setVar14(double var14) {
            Var14 = var14;
        }

        public double getVar15() {
            return Var15;
        }

        public void setVar15(double var15) {
            Var15 = var15;
        }

        public double getVar16() {
            return Var16;
        }

        public void setVar16(double var16) {
            Var16 = var16;
        }

        public double getVar17() {
            return Var17;
        }

        public void setVar17(double var17) {
            Var17 = var17;
        }

        public double getVar18() {
            return Var18;
        }

        public void setVar18(double var18) {
            Var18 = var18;
        }

        public double getVar19() {
            return Var19;
        }

        public void setVar19(double var19) {
            Var19 = var19;
        }

        public double getVar20() {
            return Var20;
        }

        public void setVar20(double var20) {
            Var20 = var20;
        }

        public double getVar21() {
            return Var21;
        }

        public void setVar21(double var21) {
            Var21 = var21;
        }

        public double getVar22() {
            return Var22;
        }

        public void setVar22(double var22) {
            Var22 = var22;
        }

        public double getVar23() {
            return Var23;
        }

        public void setVar23(double var23) {
            Var23 = var23;
        }

        public double getVar24() {
            return Var24;
        }

        public void setVar24(double var24) {
            Var24 = var24;
        }

        public double getVar25() {
            return Var25;
        }

        public void setVar25(double var25) {
            Var25 = var25;
        }

        public double getVar26() {
            return Var26;
        }

        public void setVar26(double var26) {
            Var26 = var26;
        }

        public double getVar27() {
            return Var27;
        }

        public void setVar27(double var27) {
            Var27 = var27;
        }

        public double getVar28() {
            return Var28;
        }

        public void setVar28(double var28) {
            Var28 = var28;
        }

        public double getVar29() {
            return Var29;
        }

        public void setVar29(double var29) {
            Var29 = var29;
        }

        public double getVar30() {
            return Var30;
        }

        public void setVar30(double var30) {
            Var30 = var30;
        }

        public double getVar31() {
            return Var31;
        }

        public void setVar31(double var31) {
            Var31 = var31;
        }

        public double getVar32() {
            return Var32;
        }

        public void setVar32(double var32) {
            Var32 = var32;
        }

        public double getVar33() {
            return Var33;
        }

        public void setVar33(double var33) {
            Var33 = var33;
        }

        public double getVar34() {
            return Var34;
        }

        public void setVar34(double var34) {
            Var34 = var34;
        }

        public double getVar35() {
            return Var35;
        }

        public void setVar35(double var35) {
            Var35 = var35;
        }

        public double getVar36() {
            return Var36;
        }

        public void setVar36(double var36) {
            Var36 = var36;
        }

        public double getVar37() {
            return Var37;
        }

        public void setVar37(double var37) {
            Var37 = var37;
        }

        public double getVar38() {
            return Var38;
        }

        public void setVar38(double var38) {
            Var38 = var38;
        }

        public double getVar39() {
            return Var39;
        }

        public void setVar39(double var39) {
            Var39 = var39;
        }

        public double getVar40() {
            return Var40;
        }

        public void setVar40(double var40) {
            Var40 = var40;
        }
    }
}
