package com.worldplanetesolution.aadarshcabuser.model;

public class DemoModel {
    int success;
    public Result Data;

    public DemoModel(int success, Result data) {
        this.success = success;
        Data = data;
    }

    public int getSuccess() {
        return success;
    }

    public void setSuccess(int success) {
        this.success = success;
    }

    public Result getData() {
        return Data;
    }

    public void setData(Result data) {
        Data = data;
    }
    public class Result{
        String polyline_id, student_id, instructor_id, lattitude, longitude, date, status;

        public String getPolyline_id() {
            return polyline_id;
        }

        public void setPolyline_id(String polyline_id) {
            this.polyline_id = polyline_id;
        }

        public String getStudent_id() {
            return student_id;
        }

        public void setStudent_id(String student_id) {
            this.student_id = student_id;
        }

        public String getInstructor_id() {
            return instructor_id;
        }

        public void setInstructor_id(String instructor_id) {
            this.instructor_id = instructor_id;
        }

        public String getLattitude() {
            return lattitude;
        }

        public void setLattitude(String lattitude) {
            this.lattitude = lattitude;
        }

        public String getLongitude() {
            return longitude;
        }

        public void setLongitude(String longitude) {
            this.longitude = longitude;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
}
