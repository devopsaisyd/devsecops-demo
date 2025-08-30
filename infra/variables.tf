variable "aws_region"       { type = string }
variable "app_name"         { type = string }
variable "environment"      { type = string }  # dev|stage|prod
variable "vpc_id"           { type = string }
variable "public_subnet_ids"{ type = list(string) }
variable "image_url"        { type = string }
